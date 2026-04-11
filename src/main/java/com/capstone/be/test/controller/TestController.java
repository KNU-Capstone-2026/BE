package com.capstone.be.test.controller;

import com.capstone.be.global.api.error.domain.GeneralErrorCode;
import com.capstone.be.global.api.response.CommonResponse;
import com.capstone.be.test.converter.TestConverter;
import com.capstone.be.test.dto.res.TestResDTO;
import com.capstone.be.test.service.TestQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/test")
public class TestController {

    private final TestQueryService testQueryService;

    @GetMapping
    public CommonResponse<TestResDTO> test() throws Exception {
        // 응답 코드 정의
        return CommonResponse.onSuccess(
                TestConverter.toTestingDTO("This is Test!")
        );
    }

    // 예외 상황
    @GetMapping("/exception")
    public CommonResponse<Void> exception(
            @RequestParam Long flag
    ) {

        testQueryService.checkFlag(flag);

        // 응답 코드 정의
        GeneralErrorCode code = GeneralErrorCode.BAD_REQUEST;
        return CommonResponse.onFailure(code.getMessage(), code.getCode());
    }
}
