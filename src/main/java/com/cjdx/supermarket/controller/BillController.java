package com.cjdx.supermarket.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cjdx.supermarket.entity.Bill;
import com.cjdx.supermarket.service.BillService;
import com.cjdx.supermarket.util.R;
import com.cjdx.supermarket.util.StatusCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService billService;

    @GetMapping("/list")
    public List<Bill> list() {
        return billService.list();
    }

    @PostMapping("/save")
    public R save (Bill bill){
        Bill byBillCode = billService.getByBillCode(bill.getBillCode());
        if(null != byBillCode){
            return R.createError(StatusCode.ERROR,"账单添加失败，账单编码已存在");
        }else {
            //添加日期
            bill.setCreationDate(new Date());
            bill.setModifyDate(new Date());
            billService.save(bill);
            return R.createSuccess();
        }
    }

    @RequestMapping("/getByPage")
    public R<IPage<Bill>> getByPage(@RequestParam Integer currentPage,
                                    @RequestParam Integer pageSize,
                                    String billCode,
                                    String productName,
                                    Integer providerId) {
        Map<String,Object> params = new HashMap<>();
        params.put("billCode",billCode);
        params.put("productName",productName);
        params.put("providerId",providerId);
        IPage<Bill> billByPage = billService.getBillByPage(currentPage,pageSize,params);
        return R.createSuccess(billByPage);
    }

    @GetMapping("/delete/{id}")
    public R delete(@PathVariable Long id) {
        boolean success = billService.removeById(id);
        if (success) {
            return R.createSuccess("删除成功");
        } else {
            return R.createError(StatusCode.ERROR, "删除失败：未找到该账单");
        }
    }

    @PostMapping("/update")
    public R update(Bill bill) {
        boolean success = billService.updateById(bill);
        if (success) {
            return R.createSuccess("更新成功");
        } else {
            return R.createError(StatusCode.ERROR, "更新失败：未找到该账单或数据未变更");
        }
    }
}
