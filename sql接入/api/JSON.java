package com.example.demo1.api;

/**
 * 极简 JSON 转义工具。
 *
 * 这几个接口返回结构固定（只有 success、username、message 三个字段），
 * 没必要为它引入 Jackson 或 Gson。代价是只能输出简单字符串，不能序列化对象。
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
