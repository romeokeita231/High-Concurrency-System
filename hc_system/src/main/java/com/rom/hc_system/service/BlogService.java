package com.rom.hc_system.service;

import com.rom.hc_system.model.entity.Blog;
import com.rom.hc_system.model.entity.User;
import com.rom.hc_system.model.vo.BlogVO;

import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;


public interface BlogService extends IService<Blog> {

    BlogVO getBlogVOById(long blogId, HttpServletRequest request);

    BlogVO getBlogVO(Blog blog, User loginUser);

    List<BlogVO> getBlogVOList(List<Blog> blogList, HttpServletRequest request);
}
