package com.tinyurl.util;

import java.net.MalformedURLException;
import java.net.URL;

/**
 * URL验证工具类
 * 用于校验用户输入的URL是否合法
 */
public class UrlValidator {
    
    /** URL格式正则表达式 */
    private static final String URL_REGEX = "^(https?|ftp)://[-a-zA-Z0-9+&@#/%?=~_|!:,.;]*[-a-zA-Z0-9+&@#/%=~_|]";

    /**
     * 验证URL是否合法
     * @param url 待验证的URL字符串
     * @return 合法返回true，否则返回false
     */
    public static boolean isValid(String url) {
        // 空值检查
        if (url == null || url.isBlank()) {
            return false;
        }
        // 正则匹配
        if (!url.matches(URL_REGEX)) {
            return false;
        }
        // Java URL类校验
        try {
            new URL(url);
            return true;
        } catch (MalformedURLException e) {
            return false;
        }
    }
}
