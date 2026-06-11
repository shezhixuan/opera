package com.opera.controller;

import com.opera.common.Result;
import com.opera.entity.Post;
import com.opera.entity.User;
import com.opera.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 帖子Controller
 */
@RestController
@RequestMapping("/api/post")
public class PostController {

    @Autowired
    private PostService postService;

    /**
     * 查询所有已审核帖子
     */
    @GetMapping("/list")
    public Result<List<Post>> getAllPosts(@RequestParam(required = false) String topicTag) {
        List<Post> posts;
        if (topicTag != null && !topicTag.isEmpty()) {
            posts = postService.getPostsByTopicTag(topicTag);
        } else {
            posts = postService.getAllPosts();
        }
        return Result.success(posts);
    }

    /**
     * 根据ID查询帖子
     */
    @GetMapping("/{id}")
    public Result<Post> getPostById(@PathVariable Long id) {
        Post post = postService.getPostById(id);
        if (post != null) {
            return Result.success(post);
        }
        return Result.error("帖子不存在");
    }

    /**
     * 查询我的帖子
     */
    @GetMapping("/my")
    public Result<List<Post>> getMyPosts(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        List<Post> posts = postService.getPostsByUserId(user.getId());
        return Result.success(posts);
    }

    /**
     * 发布帖子
     */
    @PostMapping("/create")
    public Result<Void> createPost(@RequestBody Post post, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        
        post.setUserId(user.getId());
        if (postService.createPost(post)) {
            return Result.success();
        }
        return Result.error("发帖失败");
    }

    /**
     * 更新帖子
     */
    @PutMapping("/update")
    public Result<Void> updatePost(@RequestBody Post post, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        
        post.setUserId(user.getId());
        if (postService.updatePost(post)) {
            return Result.success();
        }
        return Result.error("更新失败");
    }

    /**
     * 删除帖子
     */
    @DeleteMapping("/delete/{id}")
    public Result<Void> deletePost(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        
        if (postService.deletePost(id)) {
            return Result.success();
        }
        return Result.error("删除失败");
    }

    /**
     * 审核帖子(管理员)
     */
    @PutMapping("/audit/{id}")
    public Result<Void> auditPost(@PathVariable Long id, 
                                  @RequestParam Integer auditStatus,
                                  HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRoleType())) {
            return Result.error(403, "无权限");
        }
        
        if (postService.auditPost(id, auditStatus, user.getId())) {
            return Result.success();
        }
        return Result.error("审核失败");
    }

    /**
     * 查询待审核帖子(管理员)
     */
    @GetMapping("/pending")
    public Result<List<Post>> getPendingAuditPosts(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRoleType())) {
            return Result.error(403, "无权限");
        }
        
        List<Post> posts = postService.getPendingAuditPosts();
        return Result.success(posts);
    }
}
