package org.hsu.likelion.domain.user.web.dto;

import org.hsu.likelion.domain.user.entity.User;

public record SignupRes(
        Long id
) {
    public static SignupRes from(User user) {
        return new SignupRes(user.getId());
    }
}
