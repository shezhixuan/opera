package com.opera.controller;

import com.opera.common.Result;
import com.opera.entity.Opera;
import com.opera.service.OperaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 剧目Controller
 */
@RestController
@RequestMapping("/api/opera")
public class OperaController {

    @Autowired
    private OperaService operaService;

    /**
     * 查询所有剧目
     */
    @GetMapping("/list")
    public Result<List<Opera>> getAllOperas(@RequestParam(required = false) Long genreId) {
        List<Opera> operas;
        if (genreId != null) {
            operas = operaService.getOperasByGenreId(genreId);
        } else {
            operas = operaService.getAllOperas();
        }
        return Result.success(operas);
    }

    /**
     * 根据ID查询剧目
     */
    @GetMapping("/{id}")
    public Result<Opera> getOperaById(@PathVariable Long id) {
        Opera opera = operaService.getOperaById(id);
        if (opera != null) {
            return Result.success(opera);
        }
        return Result.error("剧目不存在");
    }

    /**
     * 搜索剧目
     */
    @GetMapping("/search")
    public Result<List<Opera>> searchOperas(@RequestParam String keyword) {
        List<Opera> operas = operaService.searchOperas(keyword);
        return Result.success(operas);
    }

    /**
     * 添加剧目
     */
    @PostMapping("/add")
    public Result<Void> addOpera(@RequestBody Opera opera) {
        if (operaService.addOpera(opera)) {
            return Result.success();
        }
        return Result.error("添加失败");
    }

    /**
     * 更新剧目
     */
    @PutMapping("/update")
    public Result<Void> updateOpera(@RequestBody Opera opera) {
        if (operaService.updateOpera(opera)) {
            return Result.success();
        }
        return Result.error("更新失败");
    }

    /**
     * 删除剧目
     */
    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteOpera(@PathVariable Long id) {
        if (operaService.deleteOpera(id)) {
            return Result.success();
        }
        return Result.error("删除失败");
    }
}
