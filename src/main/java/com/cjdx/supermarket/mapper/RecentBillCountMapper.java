package com.cjdx.supermarket.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cjdx.supermarket.entity.vo.RecentBillCount;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface RecentBillCountMapper extends BaseMapper<RecentBillCount> {

    public List<RecentBillCount> selectRecentBillCount();
}
