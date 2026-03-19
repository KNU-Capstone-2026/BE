package com.capstone.be.test.service;

import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.test.exception.TestErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TestQueryServiceImpl implements TestQueryService {

    @Override
    public void checkFlag(Long flag){
        if (flag == 1){
            throw new BusinessException(TestErrorCode.GENERAL_EXCEPTION);
        }
    }
}