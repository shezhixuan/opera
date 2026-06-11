package com.opera.mapper;

import com.opera.entity.Genre;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 剧种Mapper接口
 */
@Mapper
public interface GenreMapper {

    /**
     * 查询所有剧种
     */
    @Select("SELECT * FROM genre WHERE status = 1 ORDER BY sort_order ASC")
    List<Genre> selectAll();

    /**
     * 根据ID查询剧种
     */
    @Select("SELECT * FROM genre WHERE id = #{id}")
    Genre selectById(Long id);

    /**
     * 插入剧种
     */
    @Insert("INSERT INTO genre(genre_code, genre_name, origin_place, art_features, " +
            "representative_operas, image_url, opera_count, sort_order, status) " +
            "VALUES(#{genreCode}, #{genreName}, #{originPlace}, #{artFeatures}, " +
            "#{representativeOperas}, #{imageUrl}, #{operaCount}, #{sortOrder}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Genre genre);

    /**
     * 更新剧种
     */
    @Update("UPDATE genre SET genre_name=#{genreName}, origin_place=#{originPlace}, " +
            "art_features=#{artFeatures}, representative_operas=#{representativeOperas}, " +
            "image_url=#{imageUrl}, opera_count=#{operaCount}, sort_order=#{sortOrder}, " +
            "status=#{status} WHERE id=#{id}")
    int update(Genre genre);

    /**
     * 删除剧种
     */
    @Delete("DELETE FROM genre WHERE id = #{id}")
    int deleteById(Long id);
}
