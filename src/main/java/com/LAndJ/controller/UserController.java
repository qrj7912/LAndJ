package com.LAndJ.controller;

import com.LAndJ.pojo.User;
import com.LAndJ.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(path = "/user", produces="application/json;charset=utf-8")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService songService) {
        this.userService = songService;
    }


    @ResponseBody
    @RequestMapping("/hello")
    public String hello() {
        return "Hello World!";
    }

    @GetMapping("/login")
    public String login(String id) {
        User user = userService.selectById(id);
        System.out.println(user.toString());
        return "yes";
    }

    @RequestMapping(value = "/selectById", method = RequestMethod.POST)
    public void selectById(String id) {
        userService.selectById(id);
    }


    @RequestMapping(value = "/insert", method = RequestMethod.POST)
    public void insert(User user) {
        userService.insert(user);
    }

    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public void update(User user) {
        userService.update(user);
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public void delete(String id) {
        userService.delete(id);
    }

}
