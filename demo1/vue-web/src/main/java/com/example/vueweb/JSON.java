package com.example.vueweb;

/**
 * 极简 JSON 转义工具。
 *
 * 这个工程只有四个接口、返回结构固定，没必要为它引入 Jackson 或 Gson。
 * 代价是只适合输出简单字符串字段，不要拿它去序列化复杂对象。
 */
final class JSON {

    private JSON() {
    }

    /** 转义反斜杠、双引号和控制字符，避免拼出来的 JSON 被提前截断 */
    static String escape(String value) {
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
}
