package com.LAndJ.utils;

import java.util.regex.Pattern;

/**
 * calss  正则验证工具
 * author  qrj
 */
public class RegularCheckUtils {

    /**
     * 判断字符串是否符合输入的正则表达式规则
     * @param str
     * @param regular
     * @return
     */
    public boolean RegularCheckFunction(String str,String regular){
        System.out.println("------正则表达式验证------");
        boolean result = Pattern.matches(regular,str);
        return result;
    }
}
