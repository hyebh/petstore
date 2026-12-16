package com.petstore.util;

import java.security.MessageDigest;

/**
 * 密码加密工具：把用户输入的明文密码变成 64 位十六进制摘要再存库。
 * 数据库里永远不保存明文，即使库被拖走，也看不到用户的原始密码。
 */
public final class PasswordUtil {

    private PasswordUtil() {
    }

    /**
     * @param raw  用户输入的明文密码
     * @param salt 盐值，这里用用户名：同一个密码在不同账号下摘要也不同，
     *             不需要额外加字段就能做到"一账号一结果"
     */
    public static String hash(String raw, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest((raw + "{" + salt + "}").getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(64);
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("密码加密失败", e);
        }
    }
}
