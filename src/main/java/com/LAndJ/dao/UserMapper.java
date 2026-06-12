package com.LAndJ.dao;

import com.LAndJ.pojo.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserMapper {

    void insert(User user);

    User selectById(String id);

    void update(User user);

    void delete(String id);
}
