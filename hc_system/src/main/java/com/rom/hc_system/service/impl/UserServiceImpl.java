package com.rom.hc_system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.rom.hc_system.model.entity.User;
import com.rom.hc_system.service.UserService;

import jakarta.servlet.http.HttpServletRequest;

import com.rom.hc_system.constant.UserConstant;
import com.rom.hc_system.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
 * @author pine
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
                implements UserService {

        @Override
        public User getLoginUser(HttpServletRequest request) {
                return (User) request.getSession().getAttribute(UserConstant.LOGIN_USER);
        }

}
