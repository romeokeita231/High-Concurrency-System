package com.rom.hc_system.service;

import com.rom.hc_system.model.entity.User;

import jakarta.servlet.http.HttpServletRequest;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author pine
 */
public interface UserService extends IService<User> {
    User getLoginUser(HttpServletRequest request);
}
