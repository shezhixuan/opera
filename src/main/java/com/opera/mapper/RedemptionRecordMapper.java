package com.opera.mapper;

import com.opera.entity.RedemptionRecord;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 兑换记录Mapper接口
 */
@Mapper
public interface RedemptionRecordMapper {

    /**
     * 根据用户ID查询兑换记录
     */
    @Select("SELECT * FROM redemption_record WHERE user_id = #{userId} ORDER BY redemption_time DESC")
    List<RedemptionRecord> selectByUserId(Long userId);

    /**
     * 查询所有兑换记录
     */
    @Select("SELECT * FROM redemption_record ORDER BY redemption_time DESC")
    List<RedemptionRecord> selectAll();

    /**
     * 插入兑换记录
     */
    @Insert("INSERT INTO redemption_record(user_id, product_id, product_name, points_used, " +
            "redemption_time, status, remark) " +
            "VALUES(#{userId}, #{productId}, #{productName}, #{pointsUsed}, " +
            "#{redemptionTime}, #{status}, #{remark})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(RedemptionRecord record);

    /**
     * 更新兑换状态
     */
    @Update("UPDATE redemption_record SET status = #{status}, remark = #{remark} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") String status, @Param("remark") String remark);
}
