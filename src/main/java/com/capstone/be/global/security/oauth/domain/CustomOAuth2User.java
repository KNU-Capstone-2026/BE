package com.capstone.be.global.security.oauth.domain;

import com.capstone.be.user.domain.User;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Getter
public class CustomOAuth2User implements OAuth2User{

    private final User user;

    public CustomOAuth2User(User user) {
        this.user = user;
    }


    @Override
    public Map<String, Object> getAttributes() {
        return Map.of(
                "email", user.getEmail(),
                "id", user.getId()
        );
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(
                new SimpleGrantedAuthority(user.getRole().name())
        );
    }

    @Override
    public String getName() {
        return user.getEmail();
    }


    public Long getUserId() {
        return user.getId();
    }

    public String getRoleName() {
        return user.getRole().name();
    }
}
