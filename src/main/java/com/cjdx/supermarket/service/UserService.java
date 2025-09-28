package com.cjdx.supermarket.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cjdx.supermarket.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface UserService extends IService<User> {


    public User login(String userCode, String password);

    boolean save(User user);

    public IPage<User> getUserByPage(@Param("currentPage") Integer currentPage,
                                     @Param("pageSize") Integer pageSize,
                                     @Param("params") Map<String,Object> params);

    boolean updateStatus(Integer id, Integer status);
}
