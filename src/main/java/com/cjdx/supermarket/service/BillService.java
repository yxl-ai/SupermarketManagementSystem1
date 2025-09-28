package com.cjdx.supermarket.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cjdx.supermarket.entity.Bill;
import org.apache.ibatis.annotations.Param;

import java.util.Map;


public interface BillService extends IService<Bill> {

    public Bill getByBillCode(String billCode);

    public IPage<Bill> getBillByPage(@Param("currentPage") Integer currentPage,
                                     @Param("pageSize") Integer pageSize,
                                     @Param("params") Map<String,Object> params);

}
