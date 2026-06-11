package com.opera.mapper;

import com.opera.entity.Post;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 帖子Mapper接口
 */
@Mapper
public interface PostMapper {

    /**
     * 查询所有已审核通过的帖子
     */
    @Select("SELECT p.*, u.nickname as user_name, u.avatar_url as user_avatar FROM post p " +
            "LEFT JOIN user u ON p.user_id = u.id " +
            "WHERE p.audit_status = 1 AND p.status = 1 " +
            "ORDER BY p.created_time DESC")
    List<Post> selectAll();

    /**
     * 根据话题标签查询帖子
     */
    @Select("SELECT p.*, u.nickname as user_name, u.avatar_url as user_avatar FROM post p " +
            "LEFT JOIN user u ON p.user_id = u.id " +
            "WHERE p.topic_tag = #{topicTag} AND p.audit_status = 1 AND p.status = 1 " +
            "ORDER BY p.created_time DESC")
    List<Post> selectByTopicTag(String topicTag);

    /**
     * 根据用户ID查询帖子
     */
    @Select("SELECT p.*, u.nickname as user_name, u.avatar_url as user_avatar FROM post p " +
            "LEFT JOIN user u ON p.user_id = u.id " +
            "WHERE p.user_id = #{userId} AND p.status = 1 " +
            "ORDER BY p.created_time DESC")
    List<Post> selectByUserId(Long userId);

    /**
     * 查询待审核帖子
     */
    @Select("SELECT p.*, u.nickname as user_name FROM post p " +
            "LEFT JOIN user u ON p.user_id = u.id " +
            "WHERE p.audit_status = 0 ORDER BY p.created_time DESC")
    List<Post> selectPendingAudit();

    /**
     * 根据ID查询帖子
     */
    @Select("SELECT p.*, u.nickname as user_name, u.avatar_url as user_avatar FROM post p " +
            "LEFT JOIN user u ON p.user_id = u.id " +
            "WHERE p.id = #{id}")
    Post selectById(Long id);

    /**
     * 插入帖子
     */
    @Insert("INSERT INTO post(user_id, topic_tag, title, content, images, " +
            "view_count, comment_count, like_count, audit_status, status) " +
            "VALUES(#{userId}, #{topicTag}, #{title}, #{content}, #{images}, " +
            "#{viewCount}, #{commentCount}, #{likeCount}, #{auditStatus}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Post post);

    /**
     * 更新帖子
     */
    @Update("UPDATE post SET title=#{title}, content=#{content}, topic_tag=#{topicTag}, " +
            "images=#{images} WHERE id=#{id} AND user_id=#{userId}")
    int update(Post post);

    /**
     * 审核帖子
     */
    @Update("UPDATE post SET audit_status=#{auditStatus}, audit_time=NOW(), " +
            "auditor_id=#{auditorId} WHERE id=#{id}")
    int audit(@Param("id") Long id, @Param("auditStatus") Integer auditStatus, 
              @Param("auditorId") Long auditorId);

    /**
     * 增加浏览次数
     */
    @Update("UPDATE post SET view_count = view_count + 1 WHERE id = #{id}")
    int increaseViewCount(Long id);

    /**
     * 增加评论数量
     */
    @Update("UPDATE post SET comment_count = comment_count + 1 WHERE id = #{id}")
    int increaseCommentCount(Long id);

    /**
     * 删除帖子
     */
    @Update("UPDATE post SET status = 0 WHERE id = #{id}")
    int deleteById(@Param("id") Long id);
}
