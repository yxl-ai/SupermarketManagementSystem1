package com.cjdx.supermarket.controller;

import com.cjdx.supermarket.entity.vo.BillCount;
import com.cjdx.supermarket.entity.vo.RecentBillCount;
import com.cjdx.supermarket.entity.vo.RecentBillMoney;
import com.cjdx.supermarket.service.BillCountService;
import com.cjdx.supermarket.service.BillService;
import com.cjdx.supermarket.service.RecentBillCountService;
import com.cjdx.supermarket.service.RecentBillMoneyService;
import com.cjdx.supermarket.util.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//首页数据统计控制器
@RestController
@RequestMapping("/welcome")
public class WelComeController {
    @Autowired
    private BillCountService billCountService;

    @Autowired
    private RecentBillCountService recentBillCountService;

    @Autowired
    private RecentBillMoneyService recentBillMoneyService;

    //昨天，今天，本周，本月
    @GetMapping("/statBillCount")
    public R<BillCount> statBillCount() {
        BillCount billCount = billCountService.statBillCount();
        return R.createSuccess(billCount);
    }

    //统计七天账单数量
    @GetMapping("/selectRecentBillCount")
    public R<List<RecentBillCount>> selectRecentBillCount(){
        List<RecentBillCount> recentBillCounts = recentBillCountService.selectRecentBillCount();
        return R.createSuccess(recentBillCounts);
    }

    //最近的账单金额
    @GetMapping("/selectRecentBillMoney")
    public R<List<RecentBillMoney>> selectRecentBillMoney(){
        List<RecentBillMoney> recentBillMoneyList = recentBillMoneyService.selectRecentBillMoney();
        return R.createSuccess(recentBillMoneyList);
    }


}
