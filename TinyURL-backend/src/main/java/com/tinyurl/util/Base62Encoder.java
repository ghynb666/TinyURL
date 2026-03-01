package com.tinyurl.util;

/**
 * Base62编码工具类
 * 将数字转换为62进制字符串（0-9, a-z, A-Z）
 * 用于生成短链接编码
 */
public class Base62Encoder {
    
    /** Base62字符集：0-9, a-z, A-Z */
    private static final String CHARACTERS = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    
    /** 进制基数 */
    private static final int BASE = CHARACTERS.length();

    /**
     * 将数字编码为Base62字符串
     * @param number 要编码的数字（数据库自增ID）
     * @return Base62编码后的字符串
     */
    public static String encode(long number) {
        if (number == 0) {
            return String.valueOf(CHARACTERS.charAt(0));
        }
        StringBuilder sb = new StringBuilder();
        while (number > 0) {
            sb.append(CHARACTERS.charAt((int) (number % BASE)));
            number /= BASE;
        }
        return sb.reverse().toString();
    }

    /**
     * 将Base62字符串解码为数字
     * @param str Base62编码的字符串
     * @return 解码后的数字
     */
    public static long decode(String str) {
        long result = 0;
        for (int i = 0; i < str.length(); i++) {
            result = result * BASE + CHARACTERS.indexOf(str.charAt(i));
        }
        return result;
    }
}
