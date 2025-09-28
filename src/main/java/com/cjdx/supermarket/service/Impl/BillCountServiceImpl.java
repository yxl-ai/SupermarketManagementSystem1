package com.cjdx.supermarket.service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjdx.supermarket.entity.vo.BillCount;
import com.cjdx.supermarket.mapper.BillCountMapper;
import com.cjdx.supermarket.service.BillCountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BillCountServiceImpl extends ServiceImpl<BillCountMapper, BillCount> implements BillCountService {
    @Autowired
    private BillCountMapper billCountMapper;

    @Override
    public BillCount statBillCount() {
        return billCountMapper.statBillCount();
    }
}
