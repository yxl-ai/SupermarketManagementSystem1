package com.cjdx.supermarket.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cjdx.supermarket.entity.vo.RecentBillMoney;

import java.util.List;

public interface RecentBillMoneyMapper extends BaseMapper<RecentBillMoney> {

    public List<RecentBillMoney> selectRecentBillMoney();
}
