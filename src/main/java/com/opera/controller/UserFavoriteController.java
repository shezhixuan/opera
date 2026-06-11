package com.opera.controller;

import com.opera.common.Result;
import com.opera.entity.User;
import com.opera.entity.UserFavorite;
import com.opera.service.UserFavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 用户收藏Controller
 */
@RestController
@RequestMapping("/api/favorite")
public class UserFavoriteController {

    @Autowired
    private UserFavoriteService userFavoriteService;

    /**
     * 查询我的收藏
     */
    @GetMapping("/my")
    public Result<List<UserFavorite>> getMyFavorites(@RequestParam(required = false) String targetType, 
                                              HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }

        List<UserFavorite> favorites;
        if (targetType != null && !targetType.isEmpty()) {
            favorites = userFavoriteService.getFavoritesByUserIdAndType(user.getId(), targetType);
        } else {
            favorites = userFavoriteService.getFavoritesByUserId(user.getId());
        }
        return Result.success(favorites);
    }

    /**
     * 检查是否已收藏
     */
    @GetMapping("/check")
    public Result<Boolean> checkFavorite(@RequestParam String targetType,
                                       @RequestParam Long targetId,
                                       HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }

        boolean isFavorite = userFavoriteService.isFavorite(user.getId(), targetType, targetId);
        return Result.success(isFavorite);
    }

    /**
     * 添加收藏
     */
    @PostMapping("/add")
    public Result<Void> addFavorite(@RequestParam String targetType,
                                   @RequestParam Long targetId,
                                   HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }

        // 检查是否已收藏
        if (userFavoriteService.isFavorite(user.getId(), targetType, targetId)) {
            return Result.error("已收藏");
        }

        if (userFavoriteService.addFavorite(user.getId(), targetType, targetId)) {
            return Result.success();
        }
        return Result.error("收藏失败");
    }

    /**
     * 取消收藏
     */
    @DeleteMapping("/remove")
    public Result<Void> removeFavorite(@RequestParam String targetType,
                                      @RequestParam Long targetId,
                                      HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }

        if (userFavoriteService.removeFavorite(user.getId(), targetType, targetId)) {
            return Result.success();
        }
        return Result.error("取消收藏失败");
    }
}