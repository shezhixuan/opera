package com.opera.service;

import com.opera.entity.KnowledgeArticle;
import com.opera.mapper.KnowledgeArticleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

import java.util.List;

/**
 * 知识文章Service
 */
@Service
public class KnowledgeArticleService {

    @Autowired
    private KnowledgeArticleMapper knowledgeArticleMapper;

    /**
     * 查询所有已发布文章
     */
    public List<KnowledgeArticle> getAllArticles() {
        return knowledgeArticleMapper.selectAll();
    }

    /**
     * 根据分类查询文章
     */
    public List<KnowledgeArticle> getArticlesByCategory(String category) {
        return knowledgeArticleMapper.selectByCategory(category);
    }

    /**
     * 根据ID查询文章
     */
    public KnowledgeArticle getArticleById(Long id) {
        KnowledgeArticle article = knowledgeArticleMapper.selectById(id);
        if (article != null) {
            // 增加阅读次数
            knowledgeArticleMapper.increaseViewCount(id);
        }
        return article;
    }

    /**
     * 添加文章
     */
    public boolean addArticle(KnowledgeArticle article) {
        // 确保新增文章的状态为已发布(1)
        article.setStatus(1);
        // 设置默认阅读次数为0
        if (article.getViewCount() == null) {
            article.setViewCount(0);
        }
        // 如果没有设置发布日期，则使用当前时间
        if (article.getPublishDate() == null) {
            article.setPublishDate(new Date());
        }
        return knowledgeArticleMapper.insert(article) > 0;
    }

    /**
     * 更新文章
     */
    public boolean updateArticle(KnowledgeArticle article) {
        return knowledgeArticleMapper.update(article) > 0;
    }

    /**
     * 删除文章
     */
    public boolean deleteArticle(Long id) {
        return knowledgeArticleMapper.deleteById(id) > 0;
    }
}