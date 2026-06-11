package com.opera.service;

import com.opera.entity.UserFavorite;
import com.opera.mapper.UserFavoriteMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户收藏Service
 */
@Service
public class UserFavoriteService {

    @Autowired
    private UserFavoriteMapper userFavoriteMapper;

    /**
     * 根据用户ID查询收藏
     */
    public List<UserFavorite> getFavoritesByUserId(Long userId) {
        return userFavoriteMapper.selectByUserId(userId);
    }

    /**
     * 根据用户ID和目标类型查询收藏
     */
    public List<UserFavorite> getFavoritesByUserIdAndType(Long userId, String targetType) {
        return userFavoriteMapper.selectByUserIdAndType(userId, targetType);
    }

    /**
     * 检查是否已收藏
     */
    public boolean isFavorite(Long userId, String targetType, Long targetId) {
        return userFavoriteMapper.checkFavorite(userId, targetType, targetId) > 0;
    }

    /**
     * 添加收藏
     */
    public boolean addFavorite(Long userId, String targetType, Long targetId) {
        UserFavorite favorite = new UserFavorite();
        favorite.setUserId(userId);
        favorite.setTargetType(targetType);
        favorite.setTargetId(targetId);
        return userFavoriteMapper.insert(favorite) > 0;
    }

    /**
     * 取消收藏
     */
    public boolean removeFavorite(Long userId, String targetType, Long targetId) {
        return userFavoriteMapper.delete(userId, targetType, targetId) > 0;
    }
}