package com.cjdx.supermarket.service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjdx.supermarket.entity.vo.RecentBillMoney;
import com.cjdx.supermarket.mapper.RecentBillMoneyMapper;
import com.cjdx.supermarket.service.RecentBillMoneyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecentBillMoneyServiceImpl extends ServiceImpl<RecentBillMoneyMapper, RecentBillMoney> implements RecentBillMoneyService {

    @Autowired
    private RecentBillMoneyMapper recentBillMoneyMapper;

    @Override
    public List<RecentBillMoney> selectRecentBillMoney(){
        return recentBillMoneyMapper.selectRecentBillMoney();
    }
}
