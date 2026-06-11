package com.opera.controller;

import com.opera.common.Result;
import com.opera.entity.Genre;
import com.opera.service.GenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 剧种Controller
 */
@RestController
@RequestMapping("/api/genre")
public class GenreController {

    @Autowired
    private GenreService genreService;

    /**
     * 查询所有剧种
     */
    @GetMapping("/list")
    public Result<List<Genre>> getAllGenres() {
        List<Genre> genres = genreService.getAllGenres();
        return Result.success(genres);
    }

    /**
     * 根据ID查询剧种
     */
    @GetMapping("/{id}")
    public Result<Genre> getGenreById(@PathVariable Long id) {
        Genre genre = genreService.getGenreById(id);
        if (genre != null) {
            return Result.success(genre);
        }
        return Result.error("剧种不存在");
    }

    /**
     * 添加剧种
     */
    @PostMapping("/add")
    public Result<Void> addGenre(@RequestBody Genre genre) {
        if (genreService.addGenre(genre)) {
            return Result.success();
        }
        return Result.error("添加失败");
    }

    /**
     * 更新剧种
     */
    @PutMapping("/update")
    public Result<Void> updateGenre(@RequestBody Genre genre) {
        if (genreService.updateGenre(genre)) {
            return Result.success();
        }
        return Result.error("更新失败");
    }

    /**
     * 删除剧种
     */
    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteGenre(@PathVariable Long id) {
        if (genreService.deleteGenre(id)) {
            return Result.success();
        }
        return Result.error("删除失败");
    }
}
