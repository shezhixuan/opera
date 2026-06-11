package com.opera.controller;

import com.opera.common.Result;
import com.opera.entity.KnowledgeArticle;
import com.opera.service.KnowledgeArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 知识文章Controller
 */
@RestController
@RequestMapping("/api/article")
public class KnowledgeArticleController {

    @Autowired
    private KnowledgeArticleService articleService;

    /**
     * 查询所有已发布文章
     */
    @GetMapping("/list")
    public Result<List<KnowledgeArticle>> list(@RequestParam(required = false) String category) {
        List<KnowledgeArticle> articles;
        if (category != null && !category.isEmpty()) {
            articles = articleService.getArticlesByCategory(category);
        } else {
            articles = articleService.getAllArticles();
        }
        return Result.success(articles);
    }

    /**
     * 根据ID查询文章
     */
    @GetMapping("/{id}")
    public Result<KnowledgeArticle> get(@PathVariable Long id) {
        KnowledgeArticle article = articleService.getArticleById(id);
        if (article != null) {
            return Result.success(article);
        }
        return Result.error("文章不存在");
    }

    /**
     * 添加文章
     */
    @PostMapping("/add")
    public Result<Void> add(@RequestBody KnowledgeArticle article) {
        if (articleService.addArticle(article)) {
            return Result.success();
        }
        return Result.error("添加失败");
    }

    /**
     * 更新文章
     */
    @PutMapping("/update")
    public Result<Void> update(@RequestBody KnowledgeArticle article) {
        if (articleService.updateArticle(article)) {
            return Result.success();
        }
        return Result.error("更新失败");
    }

    /**
     * 删除文章
     */
    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        if (articleService.deleteArticle(id)) {
            return Result.success();
        }
        return Result.error("删除失败");
    }
}