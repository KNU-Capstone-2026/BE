package com.capstone.be.test.converter;


import com.capstone.be.test.dto.res.TestResDTO;

public class TestConverter {

    // 객체 -> DTO
    public static TestResDTO toTestingDTO(
            String testing
    ) {
        return new TestResDTO();
    }
}