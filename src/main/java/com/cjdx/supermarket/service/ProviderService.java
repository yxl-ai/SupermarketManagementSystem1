package com.cjdx.supermarket.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cjdx.supermarket.entity.Provider;
import com.cjdx.supermarket.util.R;

import java.util.List;
import java.util.Map;

public interface ProviderService extends IService <Provider> {
    R<Provider> addProvider(Provider provider);
    R<Void> deleteProvider(Long id);
    R<Provider> updateProvider(Provider provider);
    Provider getProviderById(Long id);

    public Provider getByProviderCode(String billCode);

    IPage<Provider> getProviderByPage(Integer currentPage, Integer pageSize, Map<String, Object> params);

    boolean hasRelatedBills(Long providerId);
}