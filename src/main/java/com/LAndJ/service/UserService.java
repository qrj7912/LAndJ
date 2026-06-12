package com.LAndJ.service;

import com.LAndJ.pojo.User;

public interface UserService {

    void insert(User user);

    User selectById(String id);

    void update(User user);

    void delete(String id);
}
