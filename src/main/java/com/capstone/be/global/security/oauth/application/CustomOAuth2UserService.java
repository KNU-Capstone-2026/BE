package com.capstone.be.global.security.oauth.application;

import com.capstone.be.global.security.oauth.domain.CustomOAuth2User;
import com.capstone.be.global.security.oauth.domain.info.OAuth2UserInfo;
import com.capstone.be.global.security.oauth.domain.info.OAuth2UserInfoFactory;
import com.capstone.be.user.entity.User;
import com.capstone.be.user.infrastructure.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest request){

        log.info("OAuth2 LoadUser 진입");

        OAuth2User oAuth2User = super.loadUser(request);

        log.info("OAuth2 LoadUser 통과");

        String registrationId = request.getClientRegistration().getRegistrationId();


        OAuth2UserInfo userInfo =
                OAuth2UserInfoFactory.getUserInfo(
                        registrationId,
                        oAuth2User.getAttributes()
                );

        String email = userInfo.getEmail();
        String provider = userInfo.getProvider();
        String providerId = userInfo.getProviderId();

        User user = userRepository.findByEmail(email)
                .orElseGet(() -> userRepository.save(
                        User.builder()
                                .email(email)
                                .provider(provider)
                                .providerId(providerId)
                                .build()
                ));

        return new CustomOAuth2User(user);

    }
}
