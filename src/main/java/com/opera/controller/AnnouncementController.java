package com.opera.controller;

import com.opera.common.Result;
import com.opera.entity.Announcement;
import com.opera.service.AnnouncementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 公告Controller
 */
@RestController
@RequestMapping("/api/announcement")
public class AnnouncementController {

    @Autowired
    private AnnouncementService announcementService;

    /**
     * 获取所有启用的公告
     */
    @GetMapping("/list")
    public Result<List<Announcement>> list() {
        List<Announcement> announcements = announcementService.getAllActiveAnnouncements();
        return Result.success(announcements);
    }

    /**
     * 根据ID获取公告
     */
    @GetMapping("/{id}")
    public Result<Announcement> get(@PathVariable Long id) {
        Announcement announcement = announcementService.getAnnouncementById(id);
        return Result.success(announcement);
    }

    /**
     * 添加公告
     */
    @PostMapping("/add")
    public Result<Void> add(@RequestBody Announcement announcement) {
        boolean result = announcementService.addAnnouncement(announcement);
        if (result) {
            return Result.success();
        } else {
            return Result.error("添加公告失败");
        }
    }

    /**
     * 更新公告
     */
    @PutMapping("/update")
    public Result<Void> update(@RequestBody Announcement announcement) {
        boolean result = announcementService.updateAnnouncement(announcement);
        if (result) {
            return Result.success();
        } else {
            return Result.error("更新公告失败");
        }
    }

    /**
     * 删除公告
     */
    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        boolean result = announcementService.deleteAnnouncement(id);
        if (result) {
            return Result.success();
        } else {
            return Result.error("删除公告失败");
        }
    }
}