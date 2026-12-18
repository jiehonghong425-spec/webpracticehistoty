package com.jiehiong.blog.util;

/**
 * 全局常量，统一管理 Session 键名，避免各层手写字符串不一致。
 */
public final class Constants {

    private Constants() {
    }

    /** 登录用户对象在 Session 中保存的键 */
    public static final String SESSION_USER = "loginUser";
}
