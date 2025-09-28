package com.cjdx.supermarket.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cjdx.supermarket.entity.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper extends BaseMapper<User> {
    //用户和角色的连表查询
    public User getByUserCode (String userCode);

    public IPage<User> getUserByPage(Page<User> page,
                                     @Param("ew") QueryWrapper<User> queryWrapper);


    int updateStatus(
            @Param("id") Integer id,
            @Param("status") Integer status
    );
}
