package com.LAndJ.utils;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {

    public final static String    FORMAT_DEFAULT        = "yyyy-MM-dd";
    public final static String    FORMAT_DEFAULT_ONE    = "yyMMdd";
    public final static String    FORMAT_FULL            = "yyyy-MM-dd HH:mm:ss";
    public final static String    FORMAT_FULL_12        = "yyyy-MM-dd hh:mm:ss";
    public final static String    FORMAT_FULL_ONE        = "yyyyMMddhhmmss";
    public final static String    FORMAT_FULL_TWO        = "yyyy/MM/dd HH:mm:ss";
    public final static String    FORMAT_FULL_THREE    = "yyyyMMddHHmmss";
    public final static String    FORMAT_CYCLE_NUMBER    = "yyyyMM";
    public final static String    FORMAT_DEFAULT_TWO    = "yyyyMMdd";
    public final static String    FORMAT_DEFAULT_THREE    = "HHmmss";

    /**
     * 校验时间格式是否是指定格式
     *
     * @param dateStr
     * @return 如果待检测时间不满足，返回true,否则，返回false
     */
    public static boolean isErrorDateFormat(String dateStr) {
        boolean t;
        try {
            new SimpleDateFormat(FORMAT_FULL_12).parse(dateStr);
            t = false;
        } catch (Exception e) {
            t = true;
        }
        return t;
    }

    /**
     * 将日期格式转换为字符串
     *
     * @param date
     * @param formatString
     * @return
     */
    public static String formatDateToString(Date date, String formatString) {
        if ((formatString == null) || "".equals(formatString)) {
            formatString = FORMAT_DEFAULT;
        }
        return new SimpleDateFormat(formatString).format(date);
    }

    /**
     * 将日期格式转换为字符串
     *
     * @param date
     * @param formatString
     * @return
     */
    public static String formatDateToString(Timestamp date, String formatString) {
        if ((formatString == null) || "".equals(formatString)) {
            formatString = FORMAT_DEFAULT;
        }
        return new SimpleDateFormat(formatString).format(date);
    }

    /**
     * 将日期格式转换为字符串[取服务器时间]
     *
     * @param formatString
     * @return
     */
    public static String formatDateToString(String formatString) {
        if ((formatString == null) || "".equals(formatString)) {
            formatString = FORMAT_DEFAULT;
        }
        return new SimpleDateFormat(formatString).format(new Date(System.currentTimeMillis()));
    }

    /**
     * 将字符串转换为日期
     *
     * @param strDate
     * @param formatString
     * @return
     */
    public static Date formatStringToDate(String strDate, String formatString) {
        SimpleDateFormat sdf = new SimpleDateFormat(formatString);
        Date date;
        try {
            date = sdf.parse(strDate);
        } catch (ParseException e) {
            date = new Date();
//            LOGUtil.i(Level.ERROR, strDate + ", Date format string parse error ! use current date ", e);
        }
        return date;
    }

    /**
     * 得到当前应用服务器的时间
     *
     * @return 时间
     */
    public static Date getCurrApplicationDate() {
        return new Date();
    }

    /**
     * 得到当前应用服务器的时间
     *
     * @return 时间
     */
    public static Timestamp getCurrApplicationTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
    /**
     * 将字符串日期解析为指定的日期格式字符串
     *
     * @param date
     * @return
     */
    public static String formatStringToString(String date ,String formatINString,String formatOutString) {
        return formatDateToString(formatStringToDate(date,formatINString), formatOutString);
    }
}
