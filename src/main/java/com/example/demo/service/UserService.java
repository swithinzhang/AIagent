package com.example.demo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public List<User> findAll() {
        return userMapper.selectList(null);
    }

    public User findById(Long id) {
        return userMapper.selectById(id);
    }

    public User save(User user) {
        userMapper.insert(user);
        return user;
    }

    public User updateById(Long id, User user) {
        user.setId(id);
        userMapper.updateById(user);
        return findById(id);
    }

    public void deleteById(Long id) {
        userMapper.deleteById(id);
    }
}