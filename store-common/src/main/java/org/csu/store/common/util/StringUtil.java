package org.csu.store.common.util;

import org.springframework.util.StringUtils;

/**
 * 字符串工具类
 */
public class StringUtil {

    /**
     * 判断字符串是否为空
     * @param str 字符串
     * @return true-空，false-非空
     */
    public static boolean isEmpty(String str) {
        return !StringUtils.hasText(str);
    }

    /**
     * 判断字符串是否不为空
     * @param str 字符串
     * @return true-非空，false-空
     */
    public static boolean isNotEmpty(String str) {
        return StringUtils.hasText(str);
    }

    /**
     * 判断字符串是否为空白（包括空格）
     * @param str 字符串
     * @return true-空白，false-非空白
     */
    public static boolean isBlank(String str) {
        return str == null || str.trim().length() == 0;
    }

    /**
     * 判断字符串是否不为空白
     * @param str 字符串
     * @return true-非空白，false-空白
     */
    public static boolean isNotBlank(String str) {
        return !isBlank(str);
    }

    /**
     * 去除首尾空格
     * @param str 字符串
     * @return 处理后的字符串
     */
    public static String trim(String str) {
        return str == null ? null : str.trim();
    }

    /**
     * 字符串转 Integer
     * @param str 字符串
     * @param defaultValue 默认值
     * @return 转换后的 Integer
     */
    public static Integer toInteger(String str, Integer defaultValue) {
        if (isEmpty(str)) {
            return defaultValue;
        }
        try {
            return Integer.valueOf(str);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     * 字符串转 Long
     * @param str 字符串
     * @param defaultValue 默认值
     * @return 转换后的 Long
     */
    public static Long toLong(String str, Long defaultValue) {
        if (isEmpty(str)) {
            return defaultValue;
        }
        try {
            return Long.valueOf(str);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
