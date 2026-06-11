package com.opera.controller;

import com.opera.common.Result;
import com.opera.entity.Celebrity;
import com.opera.service.CelebrityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 名家Controller
 */
@RestController
@RequestMapping("/api/celebrity")
public class CelebrityController {

    @Autowired
    private CelebrityService celebrityService;

    /**
     * 查询所有名家
     */
    @GetMapping("/list")
    public Result<List<Celebrity>> getAllCelebrities(@RequestParam(required = false) Long genreId) {
        List<Celebrity> celebrities;
        if (genreId != null) {
            celebrities = celebrityService.getCelebritiesByGenreId(genreId);
        } else {
            celebrities = celebrityService.getAllCelebrities();
        }
        return Result.success(celebrities);
    }

    /**
     * 根据ID查询名家
     */
    @GetMapping("/{id}")
    public Result<Celebrity> getCelebrityById(@PathVariable Long id) {
        Celebrity celebrity = celebrityService.getCelebrityById(id);
        if (celebrity != null) {
            return Result.success(celebrity);
        }
        return Result.error("名家不存在");
    }

    /**
     * 搜索名家
     */
    @GetMapping("/search")
    public Result<List<Celebrity>> searchCelebrities(@RequestParam String keyword) {
        List<Celebrity> celebrities = celebrityService.searchCelebrities(keyword);
        return Result.success(celebrities);
    }

    /**
     * 根据名称查找名家
     */
    @GetMapping("/getByName")
    public Result<Celebrity> getCelebrityByName(@RequestParam String name) {
        Celebrity celebrity = celebrityService.getCelebrityByName(name);
        if (celebrity != null) {
            return Result.success(celebrity);
        }
        return Result.error("名家不存在");
    }

    /**
     * 添加名家
     */
    @PostMapping("/add")
    public Result<Void> addCelebrity(@RequestBody Celebrity celebrity) {
        if (celebrityService.addCelebrity(celebrity)) {
            return Result.success();
        }
        return Result.error("添加失败");
    }

    /**
     * 更新名家
     */
    @PutMapping("/update")
    public Result<Void> updateCelebrity(@RequestBody Celebrity celebrity) {
        if (celebrityService.updateCelebrity(celebrity)) {
            return Result.success();
        }
        return Result.error("更新失败");
    }

    /**
     * 删除名家
     */
    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteCelebrity(@PathVariable Long id) {
        if (celebrityService.deleteCelebrity(id)) {
            return Result.success();
        }
        return Result.error("删除失败");
    }
}