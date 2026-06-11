package com.opera.service;

import com.opera.entity.Comment;
import com.opera.entity.PointsLog;
import com.opera.entity.User;
import com.opera.mapper.CommentMapper;
import com.opera.mapper.PostMapper;
import com.opera.mapper.PointsLogMapper;
import com.opera.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 评论Service
 */
@Service
public class CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private PostMapper postMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PointsLogMapper pointsLogMapper;

    /**
     * 根据目标查询评论
     */
    public List<Comment> getCommentsByTarget(String targetType, Long targetId) {
        return commentMapper.selectByTarget(targetType, targetId);
    }

    /**
     * 根据用户ID查询评论
     */
    public List<Comment> getCommentsByUserId(Long userId) {
        return commentMapper.selectByUserId(userId);
    }

    /**
     * 添加评论(带积分奖励)
     */
    @Transactional
    public boolean addComment(Comment comment) {
        // 设置默认值
        comment.setAuditStatus(0); // 待审核
        comment.setStatus(1);
        
        // 插入评论
        if (commentMapper.insert(comment) > 0) {
            // 如果是帖子评论，增加帖子评论数
            if ("POST".equals(comment.getTargetType())) {
                postMapper.increaseCommentCount(comment.getTargetId());
            }
            
            // 评论成功，奖励5积分
            User user = userMapper.selectById(comment.getUserId());
            if (user != null) {
                int pointsBefore = user.getPoints();
                int pointsChange = 5;
                
                // 更新用户积分
                userMapper.updatePoints(comment.getUserId(), pointsChange);
                
                // 记录积分流水
                PointsLog log = new PointsLog();
                log.setUserId(comment.getUserId());
                log.setChangeType("EARN");
                log.setChangeReason("评论奖励");
                log.setPointsChange(pointsChange);
                log.setPointsBefore(pointsBefore);
                log.setPointsAfter(pointsBefore + pointsChange);
                log.setRelatedId(comment.getId());
                pointsLogMapper.insert(log);
            }
            return true;
        }
        return false;
    }

    /**
     * 审核评论
     */
    public boolean auditComment(Long id, Integer auditStatus, Long auditorId) {
        return commentMapper.audit(id, auditStatus, auditorId) > 0;
    }

    /**
     * 删除评论
     */
    public boolean deleteComment(Long id) {
        return commentMapper.deleteById(id) > 0;
    }

    /**
     * 查询待审核评论
     */
    public List<Comment> getPendingAuditComments() {
        return commentMapper.selectPendingAudit();
    }
}
