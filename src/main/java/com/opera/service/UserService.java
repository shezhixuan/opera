package com.opera.service;

import com.opera.entity.User;
import com.opera.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户Service
 */
@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    /**
     * 用户登录
     */
    public User login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user != null && user.getPassword().equals(password) && user.getStatus() == 1) {
            return user;
        }
        return null;
    }

    /**
     * 用户注册
     */
    public boolean register(User user) {
        // 检查用户名是否已存在
        User existUser = userMapper.selectByUsername(user.getUsername());
        if (existUser != null) {
            return false;
        }
        
        // 设置默认值
        user.setRoleType("USER");
        user.setPoints(0);
        user.setStatus(1);
        
        return userMapper.insert(user) > 0;
    }

    /**
     * 根据ID查询用户
     */
    public User getUserById(Long id) {
        return userMapper.selectById(id);
    }

    /**
     * 更新用户信息
     */
    public boolean updateUser(User user) {
        return userMapper.update(user) > 0;
    }

    /**
     * 更新用户积分
     */
    public boolean updatePoints(Long userId, Integer points) {
        return userMapper.updatePoints(userId, points) > 0;
    }

    /**
     * 修改密码
     */
    public boolean changePassword(Long userId, String newPassword) {
        return userMapper.updatePassword(userId, newPassword) > 0;
    }
}
