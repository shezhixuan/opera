package com.opera.service;

import com.opera.entity.Celebrity;
import com.opera.mapper.CelebrityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 名家Service
 */
@Service
public class CelebrityService {

    @Autowired
    private CelebrityMapper celebrityMapper;

    /**
     * 查询所有名家
     */
    public List<Celebrity> getAllCelebrities() {
        return celebrityMapper.selectAll();
    }

    /**
     * 根据剧种ID查询名家
     */
    public List<Celebrity> getCelebritiesByGenreId(Long genreId) {
        return celebrityMapper.selectByGenreId(genreId);
    }

    /**
     * 根据ID查询名家
     */
    public Celebrity getCelebrityById(Long id) {
        return celebrityMapper.selectById(id);
    }

    /**
     * 搜索名家
     */
    public List<Celebrity> searchCelebrities(String keyword) {
        return celebrityMapper.search(keyword);
    }

    /**
     * 根据名称查找名家
     */
    public Celebrity getCelebrityByName(String name) {
        return celebrityMapper.selectByName(name);
    }

    /**
     * 添加名家
     */
    public boolean addCelebrity(Celebrity celebrity) {
        celebrity.setStatus(1);
        return celebrityMapper.insert(celebrity) > 0;
    }

    /**
     * 更新名家
     */
    public boolean updateCelebrity(Celebrity celebrity) {
        return celebrityMapper.update(celebrity) > 0;
    }

    /**
     * 删除名家
     */
    public boolean deleteCelebrity(Long id) {
        return celebrityMapper.deleteById(id) > 0;
    }
}