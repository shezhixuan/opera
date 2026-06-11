package com.opera.mapper;

import com.opera.entity.Celebrity;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 名家Mapper接口
 */
@Mapper
public interface CelebrityMapper {

    /**
     * 查询所有名家(关联剧种名称)
     */
    @Select("SELECT c.*, g.genre_name FROM celebrity c " +
            "LEFT JOIN genre g ON c.genre_id = g.id " +
            "WHERE c.status = 1 ORDER BY c.created_time DESC")
    List<Celebrity> selectAll();

    /**
     * 根据剧种ID查询名家
     */
    @Select("SELECT c.*, g.genre_name FROM celebrity c " +
            "LEFT JOIN genre g ON c.genre_id = g.id " +
            "WHERE c.genre_id = #{genreId} AND c.status = 1")
    List<Celebrity> selectByGenreId(Long genreId);

    /**
     * 根据ID查询名家
     */
    @Select("SELECT c.*, g.genre_name FROM celebrity c " +
            "LEFT JOIN genre g ON c.genre_id = g.id " +
            "WHERE c.id = #{id}")
    Celebrity selectById(Long id);

    /**
     * 搜索名家
     */
    @Select("<script>" +
            "SELECT c.*, g.genre_name FROM celebrity c " +
            "LEFT JOIN genre g ON c.genre_id = g.id " +
            "WHERE c.status = 1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND c.celebrity_name LIKE CONCAT('%',#{keyword},'%') " +
            "</if>" +
            "ORDER BY c.created_time DESC" +
            "</script>")
    List<Celebrity> search(@Param("keyword") String keyword);

    /**
     * 根据名称精确查找名家
     */
    @Select("SELECT c.*, g.genre_name FROM celebrity c " +
            "LEFT JOIN genre g ON c.genre_id = g.id " +
            "WHERE c.celebrity_name = #{name} AND c.status = 1 LIMIT 1")
    Celebrity selectByName(String name);

    /**
     * 插入名家
     */
    @Insert("INSERT INTO celebrity(celebrity_code, celebrity_name, genre_id, active_years, " +
            "biography, representative_works, photo_url, achievements, status) " +
            "VALUES(#{celebrityCode}, #{celebrityName}, #{genreId}, #{activeYears}, " +
            "#{biography}, #{representativeWorks}, #{photoUrl}, #{achievements}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Celebrity celebrity);

    /**
     * 更新名家
     */
    @Update("UPDATE celebrity SET celebrity_name=#{celebrityName}, genre_id=#{genreId}, " +
            "active_years=#{activeYears}, biography=#{biography}, representative_works=#{representativeWorks}, " +
            "photo_url=#{photoUrl}, achievements=#{achievements}, status=#{status} WHERE id=#{id}")
    int update(Celebrity celebrity);

    /**
     * 删除名家
     */
    @Delete("DELETE FROM celebrity WHERE id = #{id}")
    int deleteById(Long id);
}