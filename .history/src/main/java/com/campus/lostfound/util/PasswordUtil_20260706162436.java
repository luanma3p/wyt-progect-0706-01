package com.campus.lostfound.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    public static String encrypt(String rawPassword) {
        return BCrypt.hashpw(rawPassword, BCrypt.gensalt(10));
    }

    public static boolean matches(String rawPassword, String encryptedPassword) {
        try {
            return BCrypt.checkpw(rawPassword, encryptedPassword);
        } catch (Exception e) {
            return false;
        }
    }
}