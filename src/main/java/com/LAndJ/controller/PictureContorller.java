package com.LAndJ.controller;

import com.LAndJ.pojo.User;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/picture", produces="application/json;charset=utf-8")
public class PictureContorller {

    // 上传图片

    // 查询图片
    @RequestMapping(value = "selectById", method = RequestMethod.PUT)
    public void selectById(String id) {

    }

    // 新增图片
    @RequestMapping(value = "/insert", method = RequestMethod.POST)
    public void insert(User user) {

    }

    // 更改图片属性
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public void update(User user) {

    }

    // 删除图片
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public void delete(String id) {

    }
}
