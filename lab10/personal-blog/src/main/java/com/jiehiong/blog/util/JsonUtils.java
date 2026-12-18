package com.jiehiong.blog.util;

import com.jiehiong.blog.entity.Article;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * 轻量 JSON 工具。
 *
 * 本实验接口结构固定，不引入 Jackson/Gson，统一在这里手工拼接 JSON，
 * 所有字符串都经过 escape 转义，避免特殊字符破坏 JSON 结构。
 */
public final class JsonUtils {

    private JsonUtils() {
    }

    /** 转义双引号、反斜杠与控制字符 */
    public static String escape(String value) {
        if (value == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(value.length() + 8);
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '"':
                    sb.append("\\\"");
                    break;
                case '\\':
                    sb.append("\\\\");
                    break;
                case '\n':
                    sb.append("\\n");
                    break;
                case '\r':
                    sb.append("\\r");
                    break;
                case '\t':
                    sb.append("\\t");
                    break;
                default:
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
            }
        }
        return sb.toString();
    }

    /** 只含成功标记和提示信息的响应体 */
    public static String message(boolean success, String message) {
        return "{\"success\":" + success + ",\"message\":\"" + escape(message) + "\"}";
    }

    /** 把时间戳格式化为 yyyy-MM-dd HH:mm:ss */
    private static String formatTime(Timestamp time) {
        if (time == null) {
            return "";
        }
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(time);
    }

    /** 单篇文章序列化为 JSON 对象 */
    public static String toJson(Article a) {
        return "{"
                + "\"id\":" + a.getId()
                + ",\"userId\":" + a.getUserId()
                + ",\"title\":\"" + escape(a.getTitle()) + "\""
                + ",\"content\":\"" + escape(a.getContent()) + "\""
                + ",\"author\":\"" + escape(a.getAuthor()) + "\""
                + ",\"createTime\":\"" + formatTime(a.getCreateTime()) + "\""
                + "}";
    }

    /** 文章列表序列化为 JSON 数组 */
    public static String toJsonArray(List<Article> articles) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"success\":true,\"data\":[");
        if (articles != null) {
            for (int i = 0; i < articles.size(); i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(toJson(articles.get(i)));
            }
        }
        sb.append("]}");
        return sb.toString();
    }
}
