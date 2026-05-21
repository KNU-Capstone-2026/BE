package com.capstone.be.global.security.oauth.domain.info;


import lombok.Builder;

import java.util.Map;

@Builder
public class GoogleUserInfo implements OAuth2UserInfo {

    private Map<String, Object> attributes;

    public String getEmail() {
        return (String) attributes.get("email");
    }

    public String getProvider() {
        return "google";
    }

    public String getProviderId() {
        return (String) attributes.get("sub");
    }

    @Override
    public boolean isEmailVerified() {
        return Boolean.TRUE.equals(attributes.get("email_verified"));
    }
}
