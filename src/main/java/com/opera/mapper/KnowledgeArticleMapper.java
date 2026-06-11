package com.opera.mapper;

import com.opera.entity.KnowledgeArticle;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 知识文章Mapper接口
 */
@Mapper
public interface KnowledgeArticleMapper {

    /**
     * 查询所有已发布文章
     */
    @Select("SELECT k.*, u.nickname as author_name FROM knowledge_article k " +
            "LEFT JOIN user u ON k.author_id = u.id " +
            "WHERE k.status = 1 ORDER BY k.publish_date DESC")
    List<KnowledgeArticle> selectAll();

    /**
     * 根据分类查询文章
     */
    @Select("SELECT k.*, u.nickname as author_name FROM knowledge_article k " +
            "LEFT JOIN user u ON k.author_id = u.id " +
            "WHERE k.category = #{category} AND k.status = 1 " +
            "ORDER BY k.publish_date DESC")
    List<KnowledgeArticle> selectByCategory(String category);

    /**
     * 根据ID查询文章
     */
    @Select("SELECT k.*, u.nickname as author_name FROM knowledge_article k " +
            "LEFT JOIN user u ON k.author_id = u.id " +
            "WHERE k.id = #{id}")
    KnowledgeArticle selectById(Long id);

    /**
     * 插入文章
     */
    @Insert("INSERT INTO knowledge_article(title, category, content, cover_image, " +
            "author_id, view_count, publish_date, status) " +
            "VALUES(#{title}, #{category}, #{content}, #{coverImage}, " +
            "#{authorId}, #{viewCount}, #{publishDate}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(KnowledgeArticle article);

    /**
     * 更新文章
     */
    @Update("UPDATE knowledge_article SET title=#{title}, category=#{category}, " +
            "content=#{content}, cover_image=#{coverImage}, status=#{status} WHERE id=#{id}")
    int update(KnowledgeArticle article);

    /**
     * 增加阅读次数
     */
    @Update("UPDATE knowledge_article SET view_count = view_count + 1 WHERE id = #{id}")
    int increaseViewCount(Long id);

    /**
     * 删除文章
     */
    @Delete("DELETE FROM knowledge_article WHERE id = #{id}")
    int deleteById(Long id);
}
