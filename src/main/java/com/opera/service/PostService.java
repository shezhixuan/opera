package com.opera.service;

import com.opera.entity.Post;
import com.opera.entity.PointsLog;
import com.opera.entity.User;
import com.opera.mapper.PostMapper;
import com.opera.mapper.PointsLogMapper;
import com.opera.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 帖子Service
 */
@Service
public class PostService {

    @Autowired
    private PostMapper postMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PointsLogMapper pointsLogMapper;

    /**
     * 查询所有已审核帖子
     */
    public List<Post> getAllPosts() {
        return postMapper.selectAll();
    }

    /**
     * 根据话题标签查询帖子
     */
    public List<Post> getPostsByTopicTag(String topicTag) {
        return postMapper.selectByTopicTag(topicTag);
    }

    /**
     * 根据用户ID查询帖子
     */
    public List<Post> getPostsByUserId(Long userId) {
        return postMapper.selectByUserId(userId);
    }

    /**
     * 根据ID查询帖子
     */
    public Post getPostById(Long id) {
        Post post = postMapper.selectById(id);
        if (post != null) {
            // 增加浏览次数
            postMapper.increaseViewCount(id);
        }
        return post;
    }

    /**
     * 发布帖子(带积分奖励)
     */
    @Transactional
    public boolean createPost(Post post) {
        // 设置默认值
        post.setViewCount(0);
        post.setCommentCount(0);
        post.setLikeCount(0);
        post.setAuditStatus(0); // 待审核
        post.setStatus(1);
        
        // 插入帖子
        if (postMapper.insert(post) > 0) {
            // 发帖成功，奖励10积分
            User user = userMapper.selectById(post.getUserId());
            if (user != null) {
                int pointsBefore = user.getPoints();
                int pointsChange = 10;
                
                // 更新用户积分
                userMapper.updatePoints(post.getUserId(), pointsChange);
                
                // 记录积分流水
                PointsLog log = new PointsLog();
                log.setUserId(post.getUserId());
                log.setChangeType("EARN");
                log.setChangeReason("发帖奖励");
                log.setPointsChange(pointsChange);
                log.setPointsBefore(pointsBefore);
                log.setPointsAfter(pointsBefore + pointsChange);
                log.setRelatedId(post.getId());
                pointsLogMapper.insert(log);
            }
            return true;
        }
        return false;
    }

    /**
     * 审核帖子
     */
    public boolean auditPost(Long id, Integer auditStatus, Long auditorId) {
        return postMapper.audit(id, auditStatus, auditorId) > 0;
    }

    /**
     * 更新帖子
     */
    public boolean updatePost(Post post) {
        return postMapper.update(post) > 0;
    }

    /**
     * 删除帖子
     */
    public boolean deletePost(Long id) {
        return postMapper.deleteById(id) > 0;
    }

    /**
     * 查询待审核帖子
     */
    public List<Post> getPendingAuditPosts() {
        return postMapper.selectPendingAudit();
    }
}
