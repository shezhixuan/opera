package com.opera.service;

import com.opera.entity.Genre;
import com.opera.mapper.GenreMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 剧种Service
 */
@Service
public class GenreService {

    @Autowired
    private GenreMapper genreMapper;

    /**
     * 查询所有剧种
     */
    public List<Genre> getAllGenres() {
        return genreMapper.selectAll();
    }

    /**
     * 根据ID查询剧种
     */
    public Genre getGenreById(Long id) {
        return genreMapper.selectById(id);
    }

    /**
     * 添加剧种
     */
    public boolean addGenre(Genre genre) {
        // 确保新增剧种的状态为启用(1)
        genre.setStatus(1);
        // 如果没有设置排序，则设置默认排序为0，使其优先显示
        if (genre.getSortOrder() == null) {
            genre.setSortOrder(0);
        }
        return genreMapper.insert(genre) > 0;
    }

    /**
     * 更新剧种
     */
    public boolean updateGenre(Genre genre) {
        return genreMapper.update(genre) > 0;
    }

    /**
     * 删除剧种
     */
    public boolean deleteGenre(Long id) {
        return genreMapper.deleteById(id) > 0;
    }
}
