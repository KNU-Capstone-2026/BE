package com.capstone.be.global.security.oauth.domain.info;

import com.capstone.be.global.api.error.domain.GeneralErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class OAuth2UserInfoFactory {

    public static OAuth2UserInfo getUserInfo(String registrationId, Map<String, Object> attributes) {

        if(registrationId.equals("google"))
            return GoogleUserInfo.builder().attributes(attributes).build();

        throw new BusinessException(GeneralErrorCode.BAD_REQUEST);
    }
}
