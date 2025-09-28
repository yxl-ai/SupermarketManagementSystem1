package com.cjdx.supermarket.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cjdx.supermarket.entity.vo.BillCount;

public interface BillCountMapper extends BaseMapper<BillCount> {
    //统计今日账单数据，昨天，本周，本月
    public BillCount statBillCount();
}
