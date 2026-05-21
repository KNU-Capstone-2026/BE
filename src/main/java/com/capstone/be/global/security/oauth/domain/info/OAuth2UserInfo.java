package com.capstone.be.global.security.oauth.domain.info;

public interface OAuth2UserInfo {
    String getEmail();
    String getProvider();
    String getProviderId();

    default boolean isEmailVerified() {
        return true;
    }
}
