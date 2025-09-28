package com.cjdx.supermarket.service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjdx.supermarket.entity.vo.RecentBillCount;
import com.cjdx.supermarket.mapper.RecentBillCountMapper;
import com.cjdx.supermarket.service.RecentBillCountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecentBillCountServiceImpl extends ServiceImpl<RecentBillCountMapper, RecentBillCount> implements RecentBillCountService {
    @Autowired
    private RecentBillCountMapper recentBillCountMapper;


    @Override
    public List<RecentBillCount> selectRecentBillCount(){
        return recentBillCountMapper.selectRecentBillCount();
    }

}
