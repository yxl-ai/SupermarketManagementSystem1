package com.cjdx.supermarket.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cjdx.supermarket.entity.Provider;
import com.cjdx.supermarket.service.ProviderService;
import com.cjdx.supermarket.util.R;
import com.cjdx.supermarket.util.StatusCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/provider")
public class ProviderController {
    @Autowired
    private ProviderService providerService;

    @Autowired
    public ProviderController(ProviderService providerService) {
        this.providerService = providerService;
    }

    @GetMapping("/getAll")
    public R<List<Provider>> getAll(){
        List<Provider> list = providerService.list();
        return R.createSuccess(list);
    }

    /**
     * 添加供应商
     */
    @PostMapping("/add")
    public R<Provider> addProvider(Provider provider) {
        try {
            R<Provider> result = providerService.addProvider(provider);
            if (result.isFlag()) {
                return R.createSuccess(result.getData());
            } else {
                return R.createError(result.getCode(), result.getMessage());
            }
        } catch (Exception e) {
            return R.createError(StatusCode.ERROR, "添加供应商失败: " + e.getMessage());
        }
    }

    /**
     * 删除供应商
     */
    @GetMapping("/delete/{id}")
    public R delete(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();

        // 检查是否有关联的账单
        if (providerService.hasRelatedBills(id)) {
            return R.createError(StatusCode.ERROR, "已有账单，不可删除");
        }
        boolean success = providerService.removeById(id);
        result.put("success", success);
        return R.createSuccess(result);
    }


    /**
     * 更新供应商信息
     */
    @PutMapping("/update")
    public R<Provider> updateProvider(@RequestBody Provider provider) {
        try {
            R<Provider> result = providerService.updateProvider(provider);
            if (result.isFlag()) {
                return R.createSuccess(result.getData());
            } else {
                return R.createError(result.getCode(), result.getMessage());
            }
        } catch (Exception e) {
            return R.createError(StatusCode.ERROR, "更新供应商失败: " + e.getMessage());
        }
    }


    /**
     * 分页查询供应商列表（已改为POST方法）
     */
    @RequestMapping("/list")
    public R<IPage<Provider>> getByPage(@RequestParam Integer currentPage,
                                        @RequestParam Integer pageSize,
                                        String proCode,
                                        String proName){
        Map<String,Object> params = new HashMap<>();
        params.put("proCode",proCode);
        params.put("proName",proName);
        IPage<Provider>  providerByPage = providerService.getProviderByPage(currentPage,pageSize,params);
        return R.createSuccess(providerByPage);
    }


}
