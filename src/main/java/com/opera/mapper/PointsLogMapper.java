package com.opera.mapper;

import com.opera.entity.PointsLog;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 积分流水Mapper接口
 */
@Mapper
public interface PointsLogMapper {

    /**
     * 根据用户ID查询积分流水
     */
    @Select("SELECT * FROM points_log WHERE user_id = #{userId} ORDER BY created_time DESC")
    List<PointsLog> selectByUserId(Long userId);

    /**
     * 插入积分流水
     */
    @Insert("INSERT INTO points_log(user_id, change_type, change_reason, points_change, " +
            "points_before, points_after, related_id) " +
            "VALUES(#{userId}, #{changeType}, #{changeReason}, #{pointsChange}, " +
            "#{pointsBefore}, #{pointsAfter}, #{relatedId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(PointsLog log);
}
