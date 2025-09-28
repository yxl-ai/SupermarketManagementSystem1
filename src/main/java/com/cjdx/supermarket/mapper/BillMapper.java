package com.cjdx.supermarket.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cjdx.supermarket.entity.Bill;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

public interface BillMapper extends BaseMapper <Bill> {
    public  IPage<Bill> getBillByPage(Page<Bill> page,
                                      @Param("ew") QueryWrapper<Bill> queryWrapper);


}
