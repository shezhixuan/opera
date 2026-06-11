package com.opera.mapper;

import com.opera.entity.UserFavorite;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 用户收藏Mapper接口
 */
@Mapper
public interface UserFavoriteMapper {

    /**
     * 根据用户ID查询收藏
     */
    @Select("SELECT * FROM user_favorite WHERE user_id = #{userId} ORDER BY created_time DESC")
    List<UserFavorite> selectByUserId(Long userId);

    /**
     * 根据用户ID和目标类型查询收藏
     */
    @Select("SELECT * FROM user_favorite WHERE user_id = #{userId} AND target_type = #{targetType} " +
            "ORDER BY created_time DESC")
    List<UserFavorite> selectByUserIdAndType(@Param("userId") Long userId, 
                                               @Param("targetType") String targetType);

    /**
     * 检查是否已收藏
     */
    @Select("SELECT COUNT(*) FROM user_favorite WHERE user_id = #{userId} " +
            "AND target_type = #{targetType} AND target_id = #{targetId}")
    int checkFavorite(@Param("userId") Long userId, @Param("targetType") String targetType, 
                      @Param("targetId") Long targetId);

    /**
     * 添加收藏
     */
    @Insert("INSERT INTO user_favorite(user_id, target_type, target_id) " +
            "VALUES(#{userId}, #{targetType}, #{targetId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(UserFavorite favorite);

    /**
     * 取消收藏
     */
    @Delete("DELETE FROM user_favorite WHERE user_id = #{userId} " +
            "AND target_type = #{targetType} AND target_id = #{targetId}")
    int delete(@Param("userId") Long userId, @Param("targetType") String targetType, 
               @Param("targetId") Long targetId);
}
