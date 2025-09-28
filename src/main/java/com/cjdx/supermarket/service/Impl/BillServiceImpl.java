package com.cjdx.supermarket.service.Impl;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjdx.supermarket.entity.Bill;
import com.cjdx.supermarket.mapper.BillMapper;
import com.cjdx.supermarket.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BillServiceImpl extends ServiceImpl<BillMapper, Bill> implements BillService {
    @Autowired
    private BillMapper billMapper;

    @Override
    public Bill getByBillCode(String billCode) {
        //封装查询条件
        QueryWrapper<Bill> queryWrapper = new QueryWrapper<Bill>();
        queryWrapper.eq("billCode",billCode);
        return billMapper.selectOne(queryWrapper);
    }
    @Override
    public IPage<Bill> getBillByPage(Integer currentPage, Integer pageSize, Map<String,Object> params){

        //封装分页查询条件
        Page<Bill> page=new Page<>(currentPage,pageSize);
        //封装动态查询条件
        QueryWrapper<Bill> queryWrapper=new QueryWrapper<>();
        if (null != params){
            if (null != params.get("billCode") && !"".equals(params.get("billCode"))){
                queryWrapper.eq("billCode",params.get("billCode"));
            }
            if (null != params.get("productName") && !"".equals(params.get("productName"))){
                queryWrapper.like("productName",params.get("productName"));
            }
            if (null != params.get("providerId") && !"".equals(params.get("providerId"))){
                queryWrapper.eq("providerId",params.get("providerId"));
            }
        }
        return billMapper.getBillByPage(page,queryWrapper);
    }
}
