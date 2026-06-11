package com.opera.service;

import com.opera.entity.Opera;
import com.opera.mapper.OperaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 剧目Service
 */
@Service
public class OperaService {

    @Autowired
    private OperaMapper operaMapper;

    /**
     * 查询所有剧目
     */
    public List<Opera> getAllOperas() {
        return operaMapper.selectAll();
    }

    /**
     * 根据剧种ID查询剧目
     */
    public List<Opera> getOperasByGenreId(Long genreId) {
        return operaMapper.selectByGenreId(genreId);
    }

    /**
     * 根据ID查询剧目
     */
    public Opera getOperaById(Long id) {
        Opera opera = operaMapper.selectById(id);
        if (opera != null) {
            // 增加浏览次数
            operaMapper.increaseViewCount(id);
        }
        return opera;
    }

    /**
     * 根据名称查找剧目
     */
    public Opera getOperaByName(String name) {
        return operaMapper.selectByName(name);
    }

    /**
     * 搜索剧目
     */
    public List<Opera> searchOperas(String keyword) {
        return operaMapper.search(keyword);
    }

    /**
     * 添加剧目
     */
    public boolean addOpera(Opera opera) {
        opera.setStatus(1);
        opera.setViewCount(0);
        return operaMapper.insert(opera) > 0;
    }

    /**
     * 更新剧目
     */
    public boolean updateOpera(Opera opera) {
        return operaMapper.update(opera) > 0;
    }

    /**
     * 删除剧目
     */
    public boolean deleteOpera(Long id) {
        return operaMapper.deleteById(id) > 0;
    }
}