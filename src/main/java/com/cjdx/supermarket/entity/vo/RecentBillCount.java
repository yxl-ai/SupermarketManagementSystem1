package com.cjdx.supermarket.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import javax.xml.crypto.Data;
import java.util.Date;

//统计7天数量
public class RecentBillCount {
    //用于JSON数据序列化和反序列化时（java对象与JSON字符串互相转换）
    @JsonFormat(pattern = "yyyy-MM-dd")
    //用于请求参数绑定、表单提交时（String->java对象）
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date billdate;
    private Integer dailycount;

    public Date getBilldate() {
        return billdate;
    }

    public void setBilldate(Date billdate) {
        this.billdate = billdate;
    }

    public Integer getDailycount() {
        return dailycount;
    }

    public void setDailycount(Integer dailycount) {
        this.dailycount = dailycount;
    }
}
