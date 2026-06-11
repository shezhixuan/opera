package com.opera.service;

import com.opera.entity.Announcement;
import com.opera.mapper.AnnouncementMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 公告Service
 */
@Service
public class AnnouncementService {

    @Autowired
    private AnnouncementMapper announcementMapper;

    /**
     * 获取所有启用的公告
     */
    public List<Announcement> getAllActiveAnnouncements() {
        return announcementMapper.selectAll();
    }

    /**
     * 根据ID获取公告
     */
    public Announcement getAnnouncementById(Long id) {
        return announcementMapper.selectById(id);
    }

    /**
     * 添加公告
     */
    public boolean addAnnouncement(Announcement announcement) {
        if (announcement.getPublisherId() == null) {
            announcement.setPublisherId(1L); // 默认发布者ID
        }
        announcement.setStatus(1); // 默认启用
        java.util.Date now = new java.util.Date();
        announcement.setPublishTime(now);
        announcement.setCreatedTime(now);
        return announcementMapper.insert(announcement) > 0;
    }

    /**
     * 更新公告
     */
    public boolean updateAnnouncement(Announcement announcement) {
        announcement.setUpdatedTime(new java.util.Date());
        return announcementMapper.update(announcement) > 0;
    }

    /**
     * 删除公告
     */
    public boolean deleteAnnouncement(Long id) {
        return announcementMapper.deleteById(id) > 0;
    }
}