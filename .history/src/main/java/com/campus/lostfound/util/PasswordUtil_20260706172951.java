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

    /**
     * 生成 BCrypt 密码哈希，用于初始化管理员密码
     * 运行: java -cp target/classes com.campus.lostfound.util.PasswordUtil
     */
    public static void main(String[] args) {
        String password = args.length > 0 ? args[0] : "admin123";
        String hash = encrypt(password);
        System.out.println("Password: " + password);
        System.out.println("BCrypt Hash: " + hash);
        System.out.println("Verify: " + matches(password, hash));
    }
}