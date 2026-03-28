package com.wxaccounting.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wxaccounting.entity.FundOperation;

import java.util.List;

public interface FundOperationService extends IService<FundOperation> {
    List<FundOperation> getFundOperations(Long fundId);
}
