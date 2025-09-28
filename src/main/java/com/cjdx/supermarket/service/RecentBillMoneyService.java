package com.cjdx.supermarket.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.cjdx.supermarket.entity.vo.RecentBillMoney;

import java.util.List;

public interface RecentBillMoneyService extends IService<RecentBillMoney> {

    public List<RecentBillMoney> selectRecentBillMoney();
}
