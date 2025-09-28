package com.cjdx.supermarket.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjdx.supermarket.entity.vo.RecentBillCount;

import java.util.List;

public interface RecentBillCountService extends IService<RecentBillCount> {
    public List<RecentBillCount> selectRecentBillCount();
}
