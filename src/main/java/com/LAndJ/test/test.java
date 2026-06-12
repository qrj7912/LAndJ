package com.LAndJ.test;

import com.LAndJ.pojo.User;

public class test {

    // 验证值传递
    public static void main(String[] args) {
        int i = 1;
        String str = "test";
        User user = new User();
        user.setName("张三");
        UpdateUserName(user);
        System.out.println(user.toString());
        UpdateUserName1(user);
        System.out.println(user.toString());
        UpdateInt(i);
        System.out.println(i);
        UpdateString(str);
        System.out.println(str);
    }

    private static void UpdateUserName(User user){
        user = new User();
        user.setName("张三丰");
    }

    private static void UpdateUserName1(User user){
        user.setName("李四");
    }

    private static void UpdateInt(int i){
        i = 2;
    }

    private static void UpdateString(String str){
        str = "test1";
    }

}
