package com.cjdx.supermarket.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjdx.supermarket.entity.Bill;
import com.cjdx.supermarket.entity.Provider;
import com.cjdx.supermarket.mapper.BillMapper;
import com.cjdx.supermarket.mapper.ProviderMapper;
import com.cjdx.supermarket.service.ProviderService;
import com.cjdx.supermarket.util.R;
import com.cjdx.supermarket.util.StatusCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProviderServiceImpl extends ServiceImpl<ProviderMapper, Provider> implements ProviderService {

    @Autowired
    private ProviderMapper providerMapper;
    @Autowired
    private BillMapper billMapper;

    @Override
    public Provider getByProviderCode(String providerCode) {
        //封装查询条件
        QueryWrapper<Provider> queryWrapper = new QueryWrapper<Provider>();
        queryWrapper.eq("providerCode",providerCode);
        return providerMapper.selectOne(queryWrapper);
    }


    @Override
    public IPage<Provider> getProviderByPage(Integer currentPage, Integer pageSize, Map<String, Object> params) {
        // 创建分页对象
        Page<Provider> page = new Page<>(currentPage, pageSize);

        // 创建查询条件
        QueryWrapper<Provider> queryWrapper = new QueryWrapper<>();

        // 动态添加查询条件
        if (params != null) {
            if (params.containsKey("proCode") && params.get("proCode") != null && !params.get("proCode").toString().isEmpty()) {
                queryWrapper.like("proCode", params.get("proCode").toString());
            }
            if (params.containsKey("proName") && params.get("proName") != null && !params.get("proName").toString().isEmpty()) {
                queryWrapper.like("proName", params.get("proName").toString());
            }
        }

        // 执行分页查询
        return baseMapper.selectPage(page, queryWrapper);
    }

    @Transactional
    public R<Provider> addProvider(Provider provider) {
        // 检查供应商编码是否唯一
        LambdaQueryWrapper<Provider> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Provider::getProCode, provider.getProCode());
        if (this.count(queryWrapper) > 0) {
            return R.createError(StatusCode.ERROR, "供应商编码已存在");
        }

        // 设置创建时间
        provider.setCreationDate(new java.util.Date());

        // 保存供应商
        if (this.save(provider)) {
            R<Provider> result = R.createSuccess(provider);
            result.setMessage("供应商添加成功");
            return result;
        } else {
            return R.createError(StatusCode.ERROR, "添加供应商失败");
        }
    }

    @Override
    @Transactional
    public R<Void> deleteProvider(Long id) {
        // 检查供应商是否存在 - 使用 getById 替代 existsById
        Provider provider = this.getById(id);
        if (provider == null) {
            return R.createError(StatusCode.ERROR, "供应商不存在");
        }

        // 删除供应商
        if (this.removeById(id)) {
            R<Void> result = R.createSuccess();
            result.setMessage("供应商删除成功");
            return result;
        } else {
            return R.createError(StatusCode.ERROR, "删除供应商失败");
        }
    }

    @Override
    @Transactional
    public R<Provider> updateProvider(Provider provider) {
        // 检查供应商是否存在 - 使用 getById 替代 existsById
        Provider existingProvider = this.getById(provider.getId());
        if (existingProvider == null) {
            return R.createError(StatusCode.ERROR, "供应商不存在");
        }

        // 检查供应商编码是否唯一（排除自身）
        LambdaQueryWrapper<Provider> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Provider::getProCode, provider.getProCode())
                .ne(Provider::getId, provider.getId());
        if (this.count(queryWrapper) > 0) {
            return R.createError(StatusCode.ERROR, "供应商编码已存在");
        }

        // 设置修改时间
        provider.setModifyDate(new java.util.Date());

        // 更新供应商
        if (this.updateById(provider)) {
            R<Provider> result = R.createSuccess(provider);
            result.setMessage("供应商更新成功");
            return result;
        } else {
            return R.createError(StatusCode.ERROR, "更新供应商失败");
        }
    }

    @Override
    public Provider getProviderById(Long id) {
        return this.getById(id);
    }

    @Override
    public boolean hasRelatedBills(Long providerId) {
        // 检查是否有关联的账单
        LambdaQueryWrapper<Bill> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Bill::getProviderId, providerId);
        // 只需要查询数量，提高效率
        Long count = billMapper.selectCount(queryWrapper);
        return count > 0;
    }

}