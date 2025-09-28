package com.cjdx.supermarket.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjdx.supermarket.entity.User;
import com.cjdx.supermarket.mapper.UserMapper;
import com.cjdx.supermarket.service.UserService;
import com.cjdx.supermarket.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@Transactional
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Autowired
    private UserMapper userMapper;


    //实现用户登录逻辑
    @Override
    public User login(String userCode, String password){
        User loginUser = userMapper.getByUserCode(userCode);
        //判断账户是否存在
        if(loginUser!=null){
            if (PasswordUtil.match(password,loginUser.getUserPassword())){
                //脱敏处理 不返回用户密码
                loginUser.setUserPassword(null);
                loginUser.setSalt(null);
                return loginUser;
            }
        }
        return null;
    }


    @Override
    public boolean save(User user) {

        // 1. 对原始密码加密加盐
        String encodedPassword = PasswordUtil.encodeDefaultSalt(user.getUserPassword());
        // 2. 设置加密后的密码
        user.setUserPassword(encodedPassword);
        // 3. 设置用户状态为1
        user.setStatus(1);
        // 4. 调用父类的save方法（MyBatis-Plus的默认实现），返回保存结果
        return super.save(user);
    }

    @Override
    public IPage<User> getUserByPage(Integer currentPage, Integer pageSize, Map<String, Object> params) {
        Page<User> page = new Page<>(currentPage, pageSize);
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();

        // 1. 排除admin用户（核心需求：只显示非admin用户）
        queryWrapper.ne("userRole", "1");

        if (params != null) {
            if (params.get("userName") != null && !"".equals(params.get("userName"))) {
                queryWrapper.like("userName", params.get("userName")); // 模糊查询
            }
            if (params.get("userCode") != null && !"".equals(params.get("userCode"))) {
                queryWrapper.like("userCode", params.get("userCode")); // 模糊查询
            }
        }
        return userMapper.getUserByPage(page, queryWrapper);
    }

    @Override
    public boolean updateStatus(Integer id, Integer status) {
        // 1. 检查用户是否存在
        User user = userMapper.selectById(id);
        if (user == null) {
            return false; // 用户不存在
        }

        // 2. 避免重复更新（当前状态与目标状态一致时无需操作）
        if (user.getStatus().equals(status)) {
            return true; // 状态未变，视为成功
        }

        // 3. 更新状态
        int rows = userMapper.updateStatus(id, status);
        return rows > 0; // 受影响行数>0则表示更新成功
    }






}

