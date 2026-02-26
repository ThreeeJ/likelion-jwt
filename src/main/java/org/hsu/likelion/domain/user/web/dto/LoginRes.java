package org.hsu.likelion.domain.user.web.dto;

import org.hsu.likelion.domain.user.entity.User;

public record LoginRes(
        Long id,
        String email,
        String name
) {

    public static LoginRes from(User user) {
        return new LoginRes(user.getId(), user.getEmail(), user.getName());
    }
}
