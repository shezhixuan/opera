package com.opera.controller;

import com.opera.common.Result;
import com.opera.entity.Comment;
import com.opera.entity.User;
import com.opera.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 评论Controller
 */
@RestController
@RequestMapping("/api/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    /**
     * 根据目标查询评论
     */
    @GetMapping("/list")
    public Result<List<Comment>> getCommentsByTarget(@RequestParam String targetType,
                                                      @RequestParam Long targetId) {
        List<Comment> comments = commentService.getCommentsByTarget(targetType, targetId);
        return Result.success(comments);
    }

    /**
     * 查询我的评论
     */
    @GetMapping("/my")
    public Result<List<Comment>> getMyComments(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        List<Comment> comments = commentService.getCommentsByUserId(user.getId());
        return Result.success(comments);
    }

    /**
     * 添加评论
     */
    @PostMapping("/add")
    public Result<Void> addComment(@RequestBody Comment comment, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        
        comment.setUserId(user.getId());
        if (commentService.addComment(comment)) {
            return Result.success();
        }
        return Result.error("评论失败");
    }

    /**
     * 删除评论
     */
    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteComment(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        
        if (commentService.deleteComment(id)) {
            return Result.success();
        }
        return Result.error("删除失败");
    }

    /**
     * 审核评论(管理员)
     */
    @PutMapping("/audit/{id}")
    public Result<Void> auditComment(@PathVariable Long id, 
                                     @RequestParam Integer auditStatus,
                                     HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRoleType())) {
            return Result.error(403, "无权限");
        }
        
        if (commentService.auditComment(id, auditStatus, user.getId())) {
            return Result.success();
        }
        return Result.error("审核失败");
    }

    /**
     * 查询待审核评论(管理员)
     */
    @GetMapping("/pending")
    public Result<List<Comment>> getPendingAuditComments(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRoleType())) {
            return Result.error(403, "无权限");
        }
        
        List<Comment> comments = commentService.getPendingAuditComments();
        return Result.success(comments);
    }
}
