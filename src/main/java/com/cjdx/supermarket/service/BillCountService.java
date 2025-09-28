package com.cjdx.supermarket.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjdx.supermarket.entity.vo.BillCount;

public interface BillCountService extends IService<BillCount> {
    //统计今日账单数据，昨天，本周，本月
    public BillCount statBillCount();
}
