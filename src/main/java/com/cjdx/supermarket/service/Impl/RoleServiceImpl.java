package com.cjdx.supermarket.service.Impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjdx.supermarket.entity.Role;
import com.cjdx.supermarket.mapper.RoleMapper;
import com.cjdx.supermarket.service.RoleService;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {
}
