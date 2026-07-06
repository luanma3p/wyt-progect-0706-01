/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:24:37
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:24:41
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\util\DateUtil.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.util;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {

    private static final String DATE_PATTERN = "yyyy-MM-dd";
    private static final String DATETIME_PATTERN = "yyyy-MM-dd HH:mm:ss";

    public static String formatDate(Date date) {
        if (date == null) return null;
        return new SimpleDateFormat(DATE_PATTERN).format(date);
    }

    public static String formatDateTime(Date date) {
        if (date == null) return null;
        return new SimpleDateFormat(DATETIME_PATTERN).format(date);
    }

    public static String now() {
        return formatDateTime(new Date());
    }
}