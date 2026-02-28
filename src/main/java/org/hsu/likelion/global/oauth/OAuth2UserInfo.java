package org.hsu.likelion.global.oauth;

import org.hsu.likelion.domain.user.entity.UserProvider;

public interface OAuth2UserInfo {
    UserProvider getProvider();
    String getProviderId();
    String getEmail();
    String getName();
}
