package com.opera.mapper;

import com.opera.entity.Announcement;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 系统公告Mapper接口
 */
@Mapper
public interface AnnouncementMapper {

    /**
     * 查询所有启用的公告
     */
    @Select("SELECT * FROM announcement WHERE status = 1 ORDER BY publish_time DESC LIMIT 5")
    List<Announcement> selectAll();

    /**
     * 根据ID查询公告
     */
    @Select("SELECT * FROM announcement WHERE id = #{id}")
    Announcement selectById(Long id);

    /**
     * 插入公告
     */
    @Insert("INSERT INTO announcement(title, content, publisher_id, publish_time, status) " +
            "VALUES(#{title}, #{content}, #{publisherId}, #{publishTime}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Announcement announcement);

    /**
     * 更新公告
     */
    @Update("UPDATE announcement SET title=#{title}, content=#{content}, status=#{status} WHERE id=#{id}")
    int update(Announcement announcement);

    /**
     * 删除公告
     */
    @Delete("DELETE FROM announcement WHERE id = #{id}")
    int deleteById(Long id);
}
