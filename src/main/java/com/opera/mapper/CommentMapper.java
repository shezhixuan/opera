package com.opera.mapper;

import com.opera.entity.Comment;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 评论Mapper接口
 */
@Mapper
public interface CommentMapper {

    /**
     * 根据目标类型和ID查询已审核评论
     */
    @Select("SELECT c.*, u.nickname as user_name, u.avatar_url as user_avatar FROM comment c " +
            "LEFT JOIN user u ON c.user_id = u.id " +
            "WHERE c.target_type = #{targetType} AND c.target_id = #{targetId} " +
            "AND c.audit_status = 1 AND c.status = 1 " +
            "ORDER BY c.created_time DESC")
    List<Comment> selectByTarget(@Param("targetType") String targetType, @Param("targetId") Long targetId);

    /**
     * 根据用户ID查询评论
     */
    @Select("SELECT c.*, u.nickname as user_name FROM comment c " +
            "LEFT JOIN user u ON c.user_id = u.id " +
            "WHERE c.user_id = #{userId} AND c.status = 1 " +
            "ORDER BY c.created_time DESC")
    List<Comment> selectByUserId(Long userId);

    /**
     * 查询待审核评论
     */
    @Select("SELECT c.*, u.nickname as user_name FROM comment c " +
            "LEFT JOIN user u ON c.user_id = u.id " +
            "WHERE c.audit_status = 0 ORDER BY c.created_time DESC")
    List<Comment> selectPendingAudit();

    /**
     * 插入评论
     */
    @Insert("INSERT INTO comment(target_type, target_id, user_id, parent_id, content, " +
            "audit_status, status) " +
            "VALUES(#{targetType}, #{targetId}, #{userId}, #{parentId}, #{content}, " +
            "#{auditStatus}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Comment comment);

    /**
     * 审核评论
     */
    @Update("UPDATE comment SET audit_status=#{auditStatus}, audit_time=NOW(), " +
            "auditor_id=#{auditorId} WHERE id=#{id}")
    int audit(@Param("id") Long id, @Param("auditStatus") Integer auditStatus, 
              @Param("auditorId") Long auditorId);

    /**
     * 删除评论
     */
    @Update("UPDATE comment SET status = 0 WHERE id = #{id}")
    int deleteById(Long id);
}
