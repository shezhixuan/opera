package com.opera.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 页面跳转Controller
 */
@Controller
public class PageController {

    /**
     * 首页
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }

    /**
     * 登录页
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    /**
     * 注册页
     */
    @GetMapping("/register")
    public String register() {
        return "register";
    }

    /**
     * 剧种博览(票友论坛)
     */
    @GetMapping("/forum")
    public String forum() {
        return "forum";
    }

    /**
     * 名家风采
     */
    @GetMapping("/celebrities")
    public String celebrities() {
        return "celebrities";
    }

    /**
     * 名家详情
     */
    @GetMapping("/celebrity-detail")
    public String celebrityDetail() {
        return "celebrity-detail";
    }

    /**
     * 经典剧目
     */
    @GetMapping("/operas")
    public String operas() {
        return "operas";
    }

    /**
     * 剧目详情
     */
    @GetMapping("/opera-detail")
    public String operaDetail() {
        return "opera-detail";
    }

    /**
     * 积分商城
     */
    @GetMapping("/shop")
    public String shop() {
        return "shop";
    }

    /**
     * 个人中心
     */
    @GetMapping("/profile")
    public String profile() {
        return "profile";
    }

    /**
     * 管理后台
     */
    @GetMapping("/admin")
    public String admin() {
        return "admin";
    }
    
    /**
     * 戏曲知识
     */
    @GetMapping("/knowledge")
    public String knowledge() {
        return "knowledge";
    }
    
    /**
     * 文章详情
     */
    @GetMapping("/article-detail")
    public String articleDetail() {
        return "article-detail";
    }
    
    /**
     * 戏曲问答
     */
    @GetMapping("/quiz")
    public String quiz() {
        return "quiz";
    }
}
