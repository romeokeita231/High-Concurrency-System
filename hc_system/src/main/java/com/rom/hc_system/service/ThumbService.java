package com.rom.hc_system.service;

import com.rom.hc_system.model.dto.thumb.DoThumbRequest;
import com.rom.hc_system.model.entity.Thumb;

import jakarta.servlet.http.HttpServletRequest;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author pine
 */
public interface ThumbService extends IService<Thumb> {

    Boolean doThumb(DoThumbRequest doThumbRequest, HttpServletRequest request);

    Boolean undoThumb(DoThumbRequest doThumbRequest, HttpServletRequest request);

    Boolean hasThumb(Long blogId, Long userId);

}