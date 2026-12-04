
package com.campusfix.ui;

import com.campusfix.dao.NotificationDAO;
import com.campusfix.model.Notification;
import com.campusfix.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class NotificationFrame extends JFrame {

    private final User user;
    private final NotificationDAO notificationDAO;

    private JLabel unreadLabel;
    private JTable notificationTable;
    private DefaultTableModel tableModel;
    private Timer refreshTimer;

    public NotificationFrame(User user) {

        this.user = user;
        this.notificationDAO = new NotificationDAO();

        setTitle("CampusFix - My Notifications");
        setSize(950, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        JLabel heading = new JLabel("My Notifications");
        heading.setFont(new Font("Arial", Font.BOLD, 24));

        unreadLabel = new JLabel("Unread: 0");
        unreadLabel.setFont(new Font("Arial", Font.BOLD, 16));

        topPanel.add(heading, BorderLayout.WEST);
        topPanel.add(unreadLabel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Notification table
        String[] columns = {
            "Notification ID",
            "Complaint ID",
            "Message",
            "Read Status",
            "Created At"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        notificationTable = new JTable(tableModel);
        notificationTable.setRowHeight(35);
        notificationTable.setAutoResizeMode(JTable.AUTO_RESIZE_LAST_COLUMN);

        notificationTable.getColumnModel()
                .getColumn(2).setPreferredWidth(400);

        JScrollPane scrollPane = new JScrollPane(notificationTable);
        add(scrollPane, BorderLayout.CENTER);


// Double-click a notification to open its complaint tracking
notificationTable.addMouseListener(
    new java.awt.event.MouseAdapter() {

        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {

            if (e.getClickCount() == 2) {

                int selectedViewRow =
                        notificationTable.getSelectedRow();

                if (selectedViewRow == -1) {
                    return;
                }

                // Convert view row to model row (sorting support)
                int selectedRow =
                        notificationTable.convertRowIndexToModel(
                                selectedViewRow);

                int notificationId = Integer.parseInt(
                        tableModel.getValueAt(selectedRow, 0).toString());

                int complaintId = Integer.parseInt(
                        tableModel.getValueAt(selectedRow, 1).toString());

                try {

                    // Mark this notification as read
                    notificationDAO.markAsRead(
                            notificationId,
                            user.getUserId());

                    // Refresh notification list and unread count
                    loadNotifications();

                    // Open complaint tracking
                    new ComplaintTrackingFrame(
                            user,
                            complaintId
                    ).setVisible(true);

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            NotificationFrame.this,
                            "Unable to open complaint tracking: "
                                    + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        }
    }
);

        // Bottom buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));

        JButton refreshButton = new JButton("Refresh");
        JButton markSelectedButton = new JButton("Mark Selected as Read");
        JButton markAllButton = new JButton("Mark All as Read");
        JButton closeButton = new JButton("Close");

        buttonPanel.add(refreshButton);
        buttonPanel.add(markSelectedButton);
        buttonPanel.add(markAllButton);
        buttonPanel.add(closeButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Button actions
        refreshButton.addActionListener(e -> loadNotifications());

        markSelectedButton.addActionListener(
                e -> markSelectedAsRead());

        markAllButton.addActionListener(
                e -> markAllAsRead());

        closeButton.addActionListener(
                e -> dispose());

       // Load notifications when window opens
loadNotifications();

// Automatically refresh notifications every 30 seconds
refreshTimer = new Timer(30000, e -> loadNotifications());
refreshTimer.start();

// Stop timer when notification window closes
addWindowListener(new java.awt.event.WindowAdapter() {
    @Override
    public void windowClosed(java.awt.event.WindowEvent e) {
        if (refreshTimer != null) {
            refreshTimer.stop();
        }
    }
});
    }

    private void loadNotifications() {

        try {
            tableModel.setRowCount(0);

            int unreadCount =
                    notificationDAO.getUnreadCount(user.getUserId());

            unreadLabel.setText("Unread: " + unreadCount);

            List<Notification> notifications =
                    notificationDAO.getNotificationsByUserId(
                            user.getUserId());

            for (Notification notification : notifications) {

                String readStatus = notification.isRead()
                        ? "READ"
                        : "UNREAD";

                Object[] row = {
                    notification.getNotificationId(),
                    notification.getComplaintId(),
                    notification.getMessage(),
                    readStatus,
                    notification.getCreatedAt()
                };

                tableModel.addRow(row);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load notifications: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void markSelectedAsRead() {

        int selectedRow = notificationTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a notification first."
            );

            return;
        }

        int notificationId = Integer.parseInt(
                tableModel.getValueAt(selectedRow, 0).toString());

        try {

            boolean updated = notificationDAO.markAsRead(
                    notificationId,
                    user.getUserId()
            );

            if (updated) {

                JOptionPane.showMessageDialog(
                        this,
                        "Notification marked as read!"
                );

                loadNotifications();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Notification was already read or could not be updated."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void markAllAsRead() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to mark all notifications as read?",
                "Confirm Action",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            notificationDAO.markAllAsRead(user.getUserId());

            JOptionPane.showMessageDialog(
                    this,
                    "All notifications marked as read!"
            );

            loadNotifications();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
