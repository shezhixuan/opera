package com.opera.mapper;

import com.opera.entity.Opera;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 剧目Mapper接口
 */
@Mapper
public interface OperaMapper {

    /**
     * 查询所有剧目(关联剧种名称)
     */
    @Select("SELECT o.*, g.genre_name FROM opera o " +
            "LEFT JOIN genre g ON o.genre_id = g.id " +
            "WHERE o.status = 1 ORDER BY o.created_time DESC")
    List<Opera> selectAll();

    /**
     * 根据剧种ID查询剧目
     */
    @Select("SELECT o.*, g.genre_name FROM opera o " +
            "LEFT JOIN genre g ON o.genre_id = g.id " +
            "WHERE o.genre_id = #{genreId} AND o.status = 1")
    List<Opera> selectByGenreId(Long genreId);

    /**
     * 根据ID查询剧目
     */
    @Select("SELECT o.*, g.genre_name FROM opera o " +
            "LEFT JOIN genre g ON o.genre_id = g.id " +
            "WHERE o.id = #{id}")
    Opera selectById(Long id);

    /**
     * 根据名称查找剧目
     */
    @Select("SELECT o.*, g.genre_name FROM opera o " +
            "LEFT JOIN genre g ON o.genre_id = g.id " +
            "WHERE o.opera_name = #{name} AND o.status = 1 LIMIT 1")
    Opera selectByName(String name);

    /**
     * 搜索剧目
     */
    @Select("<script>" +
            "SELECT o.*, g.genre_name FROM opera o " +
            "LEFT JOIN genre g ON o.genre_id = g.id " +
            "WHERE o.status = 1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (o.opera_name LIKE CONCAT('%',#{keyword},'%') " +
            "OR o.main_actor LIKE CONCAT('%',#{keyword},'%')) " +
            "</if>" +
            "ORDER BY o.created_time DESC" +
            "</script>")
    List<Opera> search(@Param("keyword") String keyword);

    /**
     * 插入剧目
     */
    @Insert("INSERT INTO opera(opera_code, opera_name, genre_id, main_actor, plot_summary, " +
            "art_features, poster_url, video_url, audio_url, performance_year, view_count, status) " +
            "VALUES(#{operaCode}, #{operaName}, #{genreId}, #{mainActor}, #{plotSummary}, " +
            "#{artFeatures}, #{posterUrl}, #{videoUrl}, #{audioUrl}, #{performanceYear}, #{viewCount}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Opera opera);

    /**
     * 更新剧目
     */
    @Update("UPDATE opera SET opera_name=#{operaName}, genre_id=#{genreId}, main_actor=#{mainActor}, " +
            "plot_summary=#{plotSummary}, art_features=#{artFeatures}, poster_url=#{posterUrl}, " +
            "video_url=#{videoUrl}, audio_url=#{audioUrl}, performance_year=#{performanceYear}, " +
            "view_count=#{viewCount}, status=#{status} WHERE id=#{id}")
    int update(Opera opera);

    /**
     * 增加浏览次数
     */
    @Update("UPDATE opera SET view_count = view_count + 1 WHERE id = #{id}")
    int increaseViewCount(Long id);

    /**
     * 删除剧目
     */
    @Delete("DELETE FROM opera WHERE id = #{id}")
    int deleteById(Long id);
}