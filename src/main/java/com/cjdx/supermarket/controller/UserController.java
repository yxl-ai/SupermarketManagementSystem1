package com.cjdx.supermarket.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cjdx.supermarket.entity.User;
import com.cjdx.supermarket.service.UserService;
import com.cjdx.supermarket.util.PasswordUtil;
import com.cjdx.supermarket.util.R;
import com.cjdx.supermarket.util.StatusCode;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    /**
     * 查询全部记录
     * @return
     */
    @GetMapping("/getAll")
    public List<User> getAll(){
        List<User> list = userService.list();
        return list;
    }

    @PostMapping("/login")
    public R<User> login(@RequestParam String userCode,@RequestParam String password){
        System.out.println("******login*******");
        User loginUser = userService.login(userCode, password);
        //如果登录成功
        if(null != loginUser){
            //判断账户是否冻结
            if (loginUser.getStatus()==1) {
                //响应成功
                return R.createSuccess(loginUser);
            }else {
                //响应失败
                return R.createError(StatusCode.ERROR,"登录失败，用户已冻结，请联系管理员");
            }
        }else{
            return R.createError(StatusCode.ERROR,"用户名或密码错误");
        }
    }

    //更新个人资料
    @PostMapping("/update")
    public R update(User user){
        boolean result = userService.updateById(user);
        if(result){
            return R.createSuccess();

        }else {
            return R.createError();
        }
    }

    //修改密码
    @PostMapping("/updatePwd")
    public R updataPwd(Long id,String userPassword,String newPwd){
        User user = userService.getById(id);
        //判断旧密码是否相等
        if(PasswordUtil.match(userPassword,user.getUserPassword())){
            //修改新密码
            String encode = PasswordUtil.encode(newPwd,user.getSalt());
            user.setUserPassword(encode);
            userService.updateById(user);
            return R.createSuccess();

        }else {
            return R.createError(StatusCode.ERROR,"修改失败，旧密码错误");
        }
    }


    //注销账户（物理删除）
    @GetMapping("/logout")
    public R logout(@PathVariable Long id){
        boolean result = userService.removeById(id);
        if(result){
            return R.createSuccess("账户注销成功");
        }else{
            return R.createError(StatusCode.ERROR,"账户注销失败");
        }
    }

//    // 注销接口：销毁 Session 并返回成功响应
//    @GetMapping("/logout")
//    public Map<String, String> logout(HttpSession session) {
//        // 核心：销毁当前用户的 Session（清除服务器端登录状态）
//        session.invalidate();
//
//        // 返回响应给前端
//        Map<String, String> result = new HashMap<>();
//        result.put("code", "00");
//        result.put("message", "退出成功");
//        return result;
//    }

    //添加用户
    @PostMapping("/add")
    public R add(User user){
        userService.save(user);
        return R.createSuccess();
    }

    @RequestMapping ("/getByPage")
    public R<IPage<User>> getByPage(
            @RequestParam Integer currentPage,
            @RequestParam Integer pageSize,
            String userCode,
            String userName
    ) {
        Map<String, Object> params = new HashMap<>();
        params.put("userCode", userCode);
        params.put("userName", userName);
        IPage<User> page = userService.getUserByPage(currentPage, pageSize, params);
        return R.createSuccess(page);
    }

    //修改冻结状态
    @PostMapping("/updateStatus")
    public R<String> updateStatus(
            @RequestParam("id") Integer id,
            @RequestParam("status") Integer status
    ) {
        // 参数校验
        if (id == null || status == null) {
            return R.createError(StatusCode.ERROR, "参数不能为空");
        }
        if (status != 1 && status != 2) {
            return R.createError(StatusCode.ERROR, "状态值只能是1（正常）或2（冻结）");
        }

        // 调用Service处理业务
        boolean isSuccess = userService.updateStatus(id, status);
        if (isSuccess) {
            String message = status == 1 ? "用户启用成功" : "用户冻结成功";
            return R.createSuccess(message); // 返回成功响应
        } else {
            return R.createError(StatusCode.ERROR, "用户不存在或状态更新失败");
        }
    }

}
