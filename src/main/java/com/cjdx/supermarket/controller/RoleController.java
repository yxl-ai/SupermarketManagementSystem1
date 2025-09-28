package com.cjdx.supermarket.controller;

import com.cjdx.supermarket.entity.Role;
import com.cjdx.supermarket.service.RoleService;
import com.cjdx.supermarket.util.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    public RoleService roleService;

    @GetMapping("/getAll")
    public R<List<Role>> getAll(){
        List<Role> list = roleService.list();
        return R.createSuccess(list);
    }
}
