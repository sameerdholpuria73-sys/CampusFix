
package com.campusfix.ui;

import com.campusfix.dao.NotificationDAO;
import com.campusfix.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class StudentDashboardFrame extends JFrame {

    private final User user;
    private final NotificationDAO notificationDAO;

    private JLabel notificationButtonLabel;
    private JLabel notificationBadge;

    // CampusFix theme colors
    private static final Color NAVY =
            new Color(16, 43, 78);

    private static final Color NAVY_LIGHT =
            new Color(25, 58, 99);

    private static final Color BLUE =
            new Color(37, 99, 235);

    private static final Color BACKGROUND =
            new Color(244, 247, 251);

    private static final Color TEXT =
            new Color(30, 41, 59);

    private static final Color MUTED =
            new Color(100, 116, 139);

    private static final Font NORMAL_FONT =
            new Font("Segoe UI", Font.PLAIN, 14);

    private static final Font BOLD_FONT =
            new Font("Segoe UI", Font.BOLD, 14);

    public StudentDashboardFrame(User user) {

        this.user = user;
        this.notificationDAO = new NotificationDAO();

        setTitle("CampusFix | Student Dashboard");
        setSize(1100, 720);
        setMinimumSize(new Dimension(850, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout());

        // Create main sections
        add(createSidebar(), BorderLayout.WEST);
        add(createMainContent(), BorderLayout.CENTER);

        // Load notification count
        refreshUnreadCount();
    }

    // ================= SIDEBAR =================

    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setBackground(NAVY);
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setBorder(new EmptyBorder(28, 20, 25, 15));
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("CampusFix");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 25));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("STUDENT PORTAL");
        subtitle.setFont(new Font("Segoe UI", Font.BOLD, 10));
        subtitle.setForeground(new Color(180, 200, 225));
        subtitle.setBorder(new EmptyBorder(8, 3, 0, 0));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        top.add(logo);
        top.add(subtitle);

        JPanel navigation = new JPanel();
        navigation.setOpaque(false);
        navigation.setBorder(new EmptyBorder(10, 12, 10, 12));
        navigation.setLayout(new BoxLayout(navigation, BoxLayout.Y_AXIS));

navigation.add(createNavButton("Dashboard", true));
        navigation.add(Box.createVerticalStrut(12));

       JButton submit = createNavButton("Submit Complaint", false);

        submit.addActionListener(e ->
                new SubmitComplaintFrame(user).setVisible(true));

        navigation.add(submit);
        navigation.add(Box.createVerticalStrut(8));

JButton complaints = createNavButton("My Complaints", false);

        complaints.addActionListener(e ->
                new MyComplaintsFrame(user).setVisible(true));

        navigation.add(complaints);
        navigation.add(Box.createVerticalStrut(8));

JButton notifications = createNavButton("Notifications", false);

        notifications.addActionListener(e ->
                openNotifications());

        navigation.add(notifications);

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.setBorder(new EmptyBorder(10, 12, 22, 12));
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));
JButton logout = createNavButton("Logout", false);

        logout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        bottom.add(logout);

        sidebar.add(top, BorderLayout.NORTH);
        sidebar.add(navigation, BorderLayout.CENTER);
        sidebar.add(bottom, BorderLayout.SOUTH);

        return sidebar;
    }

   
private JButton createNavButton(String text, boolean selected) {

    JButton button = new JButton(text);

    button.setFont(BOLD_FONT);
    button.setForeground(Color.WHITE);
    button.setBackground(selected ? BLUE : NAVY);

    button.setHorizontalAlignment(SwingConstants.LEFT);
    button.setBorder(new EmptyBorder(14, 15, 14, 10));
    button.setFocusPainted(false);

    // Important Swing button fixes
    button.setOpaque(true);
    button.setContentAreaFilled(true);
    button.setBorderPainted(false);

    button.setCursor(
        Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
    );

    button.setMaximumSize(
        new Dimension(Integer.MAX_VALUE, 48)
    );

    button.setAlignmentX(Component.LEFT_ALIGNMENT);

    button.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            if (!selected) {
                button.setBackground(NAVY_LIGHT);
            }
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            if (!selected) {
                button.setBackground(NAVY);
            }
        }
    });

    return button;
}

    // ================= MAIN CONTENT =================

    private JPanel createMainContent() {

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(BACKGROUND);
        main.setBorder(new EmptyBorder(28, 32, 25, 32));

        main.add(createHeader(), BorderLayout.NORTH);
        JScrollPane dashboardScroll = new JScrollPane(
        createDashboardBody()
);

dashboardScroll.setBorder(null);

dashboardScroll.setHorizontalScrollBarPolicy(
        JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
);

dashboardScroll.setVerticalScrollBarPolicy(
        JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
);

dashboardScroll.getViewport().setBackground(BACKGROUND);

dashboardScroll.getVerticalScrollBar().setUnitIncrement(16);

main.add(dashboardScroll, BorderLayout.CENTER);

        return main;
    }

    // ================= HEADER =================

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel welcomePanel = new JPanel();
        welcomePanel.setOpaque(false);
        welcomePanel.setLayout(
                new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));

        JLabel welcome = new JLabel(
                "Welcome back, " + user.getFullName() + " !");

        welcome.setFont(
                new Font("Segoe UI", Font.BOLD, 27));

        welcome.setForeground(TEXT);

        JLabel description = new JLabel(
                "Manage and track your college complaints.");

        description.setFont(NORMAL_FONT);
        description.setForeground(MUTED);

        welcomePanel.add(welcome);
        welcomePanel.add(Box.createVerticalStrut(6));
        welcomePanel.add(description);

        JPanel profilePanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 5));

        profilePanel.setOpaque(false);

        notificationButtonLabel = new JLabel(
                "Notifications");

        notificationButtonLabel.setFont(BOLD_FONT);
        notificationButtonLabel.setForeground(BLUE);

        notificationBadge = new JLabel("0");

        notificationBadge.setOpaque(true);
        notificationBadge.setBackground(
                new Color(220, 38, 38));

        notificationBadge.setForeground(Color.WHITE);
        notificationBadge.setFont(
                new Font("Segoe UI", Font.BOLD, 11));

        notificationBadge.setBorder(
                new EmptyBorder(4, 8, 4, 8));

        JButton notificationButton = new JButton(
                "Notifications");

        styleSmallButton(notificationButton, BLUE);

        notificationButton.addActionListener(
                e -> openNotifications());

        profilePanel.add(notificationButton);

        notificationBadge.setHorizontalAlignment(
        SwingConstants.CENTER
);

notificationBadge.setVisible(false);

profilePanel.add(notificationBadge);

        JLabel avatar = new JLabel(
                getInitials(user.getFullName()));

        avatar.setOpaque(true);
        avatar.setBackground(new Color(219, 234, 254));
        avatar.setForeground(BLUE);
        avatar.setFont(
                new Font("Segoe UI", Font.BOLD, 16));

        avatar.setHorizontalAlignment(
                SwingConstants.CENTER);

        avatar.setPreferredSize(new Dimension(42, 42));

        profilePanel.add(avatar);

        header.add(welcomePanel, BorderLayout.CENTER);
        header.add(profilePanel, BorderLayout.EAST);

        return header;
    }

    // ================= DASHBOARD BODY =================

    private JPanel createDashboardBody() {

        JPanel body = new JPanel();
        body.setOpaque(false);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));

        body.setAlignmentX(Component.LEFT_ALIGNMENT);
body.setBorder(new EmptyBorder(5, 5, 15, 5));

        // Profile information card
        JPanel profileCard = new JPanel(
                new BorderLayout(10, 5));

        profileCard.setBackground(Color.WHITE);
        profileCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(226, 232, 240)),
                        new EmptyBorder(16, 18, 16, 18)
                ));

        JLabel profileTitle = new JLabel(
                "Student Profile");

        profileTitle.setFont(BOLD_FONT);
        profileTitle.setForeground(TEXT);

        JLabel profileDetails = new JLabel(
                "Student ID: " + user.getUserId()
                + "     |     Email: " + user.getEmail()
                + "     |     Role: " + user.getRole()
        );
        profileCard.setAlignmentX(Component.LEFT_ALIGNMENT);
profileCard.setMaximumSize(
    new Dimension(Integer.MAX_VALUE, 100)
);
        profileDetails.setFont(NORMAL_FONT);
        profileDetails.setForeground(MUTED);

        profileCard.add(profileTitle, BorderLayout.NORTH);
        profileCard.add(profileDetails, BorderLayout.CENTER);

        body.add(profileCard);
        body.add(Box.createVerticalStrut(25));

        JLabel sectionTitle = new JLabel("Quick Actions");
        sectionTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 20));
        sectionTitle.setForeground(TEXT);

        sectionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        body.add(sectionTitle);
        body.add(Box.createVerticalStrut(15));


        // Action cards
JPanel cards = new JPanel(
    new GridLayout(2, 2, 18, 18)
);

cards.setOpaque(false);
cards.setAlignmentX(Component.LEFT_ALIGNMENT);
cards.setMaximumSize(
    new Dimension(Integer.MAX_VALUE, 330)
);

        cards.setAlignmentX(Component.LEFT_ALIGNMENT);

        cards.add(createActionCard(
                "01",
                "Submit New Complaint",
                "Report a new issue on your campus.",
                "Open Complaint Form",
                new Color(219, 234, 254),
                BLUE,
                () -> new SubmitComplaintFrame(user)
                        .setVisible(true)
        ));

        cards.add(createActionCard(
                "02",
                "My Complaints",
                "View and track your submitted complaints.",
                "View Complaints",
                new Color(220, 252, 231),
                new Color(22, 163, 74),
                () -> new MyComplaintsFrame(user)
                        .setVisible(true)
        ));

        cards.add(createActionCard(
                "03",
                "Notifications",
                "See the latest updates from administrators.",
                "View Notifications",
                new Color(243, 232, 255),
                new Color(147, 51, 234),
                this::openNotifications
        ));

        cards.add(createActionCard(
                "04",
                "Complaint Support",
                "Keep track of progress on reported issues.",
                "Open My Complaints",
                new Color(255, 237, 213),
                new Color(234, 88, 12),
                () -> new MyComplaintsFrame(user)
                        .setVisible(true)
        ));

        body.add(cards);
        body.add(Box.createVerticalStrut(22));

        // Notification information panel
        JPanel infoCard = new JPanel(new BorderLayout(10, 8));

        infoCard.setBackground(Color.WHITE);
        infoCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(226, 232, 240)),
                        new EmptyBorder(18, 20, 18, 20)
                ));

        JLabel infoTitle = new JLabel(
                "Stay Updated!");

        infoTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 17));

        infoTitle.setForeground(TEXT);

        JLabel infoText = new JLabel(
                "Check your notifications regularly "
                + "to see complaint status updates and admin remarks.");

        infoText.setFont(NORMAL_FONT);
        infoText.setForeground(MUTED);

        infoCard.add(infoTitle, BorderLayout.NORTH);
        infoCard.add(infoText, BorderLayout.CENTER);

        body.add(infoCard);
        infoCard.setAlignmentX(Component.LEFT_ALIGNMENT);
infoCard.setMaximumSize(
    new Dimension(Integer.MAX_VALUE, 100)
);

        return body;
    }
    
    // ================= ACTION CARD =================

    private JPanel createActionCard(
            String icon,
            String title,
            String description,
            String buttonText,
            Color iconBackground,
            Color accent,
            Runnable action) {

        JPanel card = new JPanel(new BorderLayout(10, 8));

        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(226, 232, 240)),
                        new EmptyBorder(15, 16, 15, 16)
                ));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setOpaque(true);
        iconLabel.setBackground(iconBackground);
        iconLabel.setForeground(accent);

        iconLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 25));

        iconLabel.setHorizontalAlignment(
                SwingConstants.CENTER);

        iconLabel.setPreferredSize(
                new Dimension(48, 48));

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(
                new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(BOLD_FONT);
        titleLabel.setForeground(TEXT);

        JLabel descriptionLabel = new JLabel(
                "<html><div style='width:180px'>"
                + description + "</div></html>");

        descriptionLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 12));

        descriptionLabel.setForeground(MUTED);

        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(7));
        textPanel.add(descriptionLabel);

        JButton actionButton = new JButton(buttonText);
        styleSmallButton(actionButton, accent);

        actionButton.addActionListener(e -> action.run());

        card.add(iconLabel, BorderLayout.NORTH);
        card.add(textPanel, BorderLayout.CENTER);
        card.add(actionButton, BorderLayout.SOUTH);

        return card;
    }

    // ================= BUTTON STYLING =================

   
private void styleSmallButton(
        JButton button, Color background) {

    button.setFont(
        new Font("Segoe UI", Font.BOLD, 13)
    );

    button.setForeground(Color.WHITE);
    button.setBackground(background);

    button.setOpaque(true);
    button.setContentAreaFilled(true);
    button.setBorderPainted(false);
    button.setFocusPainted(false);

    button.setBorder(
        new EmptyBorder(11, 15, 11, 15)
    );

    button.setCursor(
        Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
    );

    button.setAlignmentX(Component.LEFT_ALIGNMENT);
}


    // ================= NOTIFICATIONS =================

    private void openNotifications() {

        NotificationFrame notificationFrame =
                new NotificationFrame(user);

        notificationFrame.addWindowListener(
                new WindowAdapter() {

                    @Override
                    public void windowClosed(WindowEvent e) {
                        refreshUnreadCount();
                    }
                });

        notificationFrame.setVisible(true);
    }

private void refreshUnreadCount() {

    try {

        int count = notificationDAO.getUnreadCount(
                user.getUserId()
        );

        notificationBadge.setText(
                count > 99 ? "99+" : String.valueOf(count)
        );

        notificationBadge.setVisible(count > 0);

        notificationBadge.setToolTipText(
                count + " unread notifications"
        );

    } catch (Exception e) {

        notificationBadge.setText("!");
        notificationBadge.setVisible(true);

        System.err.println(
                "Unable to load unread notifications: "
                + e.getMessage()
        );
    }

    revalidate();
    repaint();
}

    // ================= HELPER =================

    private String getInitials(String name) {

        if (name == null || name.trim().isEmpty()) {
            return "S";
        }

        String[] parts = name.trim().split("\\s+");

        if (parts.length == 1) {
            return parts[0].substring(0, 1).toUpperCase();
        }

        return (
                parts[0].substring(0, 1)
                + parts[parts.length - 1].substring(0, 1)
        ).toUpperCase();
    }
}
