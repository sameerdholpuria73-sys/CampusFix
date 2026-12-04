package com.campusfix.util;

public class PasswordTest {

    public static void main(String[] args) throws Exception {

        String password = "CampusFix@123";

        String hashedPassword =
            PasswordUtil.hashPassword(password);

        System.out.println("Original Password: " + password);

        System.out.println(
            "Hashed Password: " + hashedPassword
        );

        boolean correctPassword =
            PasswordUtil.verifyPassword(
                password,
                hashedPassword
            );

        boolean wrongPassword =
            PasswordUtil.verifyPassword(
                "WrongPassword",
                hashedPassword
            );

        System.out.println(
            "Correct Password: " + correctPassword
        );

        System.out.println(
            "Wrong Password: " + wrongPassword
        );
    }
}
