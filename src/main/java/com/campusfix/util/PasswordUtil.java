package com.campusfix.util;

import java.security.SecureRandom;
import java.security.MessageDigest;
import java.security.spec.KeySpec;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    private static final int ITERATIONS = 210000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private static byte[] generateHash(
            char[] password,
            byte[] salt,
            int iterations) throws Exception {

        KeySpec spec = new PBEKeySpec(
            password,
            salt,
            iterations,
            KEY_LENGTH
        );

        SecretKeyFactory factory =
            SecretKeyFactory.getInstance(
                "PBKDF2WithHmacSHA256"
            );

        return factory.generateSecret(spec).getEncoded();
    }

    public static String hashPassword(String password)
            throws Exception {

        byte[] salt = new byte[SALT_LENGTH];

        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        byte[] hash = generateHash(
            password.toCharArray(),
            salt,
            ITERATIONS
        );

        return "pbkdf2$" + ITERATIONS + "$"
            + Base64.getEncoder().encodeToString(salt)
            + "$"
            + Base64.getEncoder().encodeToString(hash);
    }

    public static boolean verifyPassword(
            String password,
            String storedHash) throws Exception {

        String[] parts = storedHash.split("\\$");

        if (parts.length != 4 ||
            !parts[0].equals("pbkdf2")) {
            return false;
        }

        int iterations = Integer.parseInt(parts[1]);

        if (iterations < 1 || iterations > 1000000) {
            return false;
        }

        byte[] salt = Base64.getDecoder()
            .decode(parts[2]);

        byte[] expectedHash = Base64.getDecoder()
            .decode(parts[3]);

        byte[] actualHash = generateHash(
            password.toCharArray(),
            salt,
            iterations
        );

        return MessageDigest.isEqual(
            expectedHash,
            actualHash
        );
    }
}
