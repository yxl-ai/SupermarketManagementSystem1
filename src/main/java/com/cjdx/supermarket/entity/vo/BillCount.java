package com.cjdx.supermarket.entity.vo;
//账单数量统计vo类

public class BillCount {
    private Integer todaycount;
    private Integer yesterdaycount;
    private Integer weekcount;
    private Integer monthcount;

    public Integer getTodaycount() {
        return todaycount;
    }

    public void setTodaycount(Integer todaycount) {
        this.todaycount = todaycount;
    }

    public Integer getYesterdaycount() {
        return yesterdaycount;
    }

    public void setYesterdaycount(Integer yesterdaycount) {
        this.yesterdaycount = yesterdaycount;
    }

    public Integer getWeekcount() {
        return weekcount;
    }

    public void setWeekcount(Integer weekcount) {
        this.weekcount = weekcount;
    }

    public Integer getMonthcount() {
        return monthcount;
    }

    public void setMonthcount(Integer monthcount) {
        this.monthcount = monthcount;
    }
}
