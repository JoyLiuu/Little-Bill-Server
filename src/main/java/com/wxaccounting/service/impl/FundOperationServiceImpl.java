package com.wxaccounting.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wxaccounting.entity.FundOperation;
import com.wxaccounting.mapper.FundOperationMapper;
import com.wxaccounting.service.FundOperationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FundOperationServiceImpl extends ServiceImpl<FundOperationMapper, FundOperation> implements FundOperationService {

    @Override
    public List<FundOperation> getFundOperations(Long fundId) {
        LambdaQueryWrapper<FundOperation> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FundOperation::getFundId, fundId)
               .eq(FundOperation::getDeleted, 0)
               .orderByDesc(FundOperation::getCreateTime);
        return list(wrapper);
    }
}
