package com.opera.controller;

import com.opera.common.Result;
import com.opera.entity.User;
import com.opera.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/**
 * 用户Controller
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<User> login(@RequestParam String username, 
                              @RequestParam String password,
                              HttpSession session) {
        User user = userService.login(username, password);
        if (user != null) {
            // 登录成功，保存到session
            session.setAttribute("user", user);
            return Result.success("登录成功", user);
        }
        return Result.error("用户名或密码错误");
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<Void> register(@RequestBody User user) {
        if (userService.register(user)) {
            return Result.success();
        }
        return Result.error("用户名已存在");
    }

    /**
     * 用户退出
     */
    @PostMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        session.removeAttribute("user");
        return Result.success();
    }

    /**
     * 获取当前登录用户
     */
    @GetMapping("/current")
    public Result<User> getCurrentUser(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            // 重新查询最新的用户信息(包括积分)
            user = userService.getUserById(user.getId());
            session.setAttribute("user", user);
            return Result.success(user);
        }
        return Result.error(401, "未登录");
    }

    /**
     * 更新用户信息
     */
    @PutMapping("/update")
    public Result<Void> updateUser(@RequestBody User user, HttpSession session) {
        User currentUser = (User) session.getAttribute("user");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        
        user.setId(currentUser.getId());
        if (userService.updateUser(user)) {
            // 更新session中的用户信息
            session.setAttribute("user", userService.getUserById(currentUser.getId()));
            return Result.success();
        }
        return Result.error("更新失败");
    }

    /**
     * 修改密码
     */
    @PostMapping("/change-password")
    public Result<Void> changePassword(@RequestParam String oldPassword,
                                       @RequestParam String newPassword,
                                       HttpSession session) {
        User currentUser = (User) session.getAttribute("user");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        
        // 验证原密码
        User user = userService.getUserById(currentUser.getId());
        if (user == null || !user.getPassword().equals(oldPassword)) {
            return Result.error("原密码错误");
        }
        
        // 更新密码
        if (userService.changePassword(currentUser.getId(), newPassword)) {
            return Result.success();
        }
        return Result.error("密码修改失败");
    }
}
