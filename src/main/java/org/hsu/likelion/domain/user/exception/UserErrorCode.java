package org.hsu.likelion.domain.user.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.hsu.likelion.global.response.code.BaseResponseCode;

import static org.hsu.likelion.global.constant.StaticValue.CONFLICT;
import static org.hsu.likelion.global.constant.StaticValue.UNAUTHORIZED;

@Getter
@AllArgsConstructor
public enum UserErrorCode implements BaseResponseCode {

    USER_LOGIN_FAILED("USER_401", UNAUTHORIZED, "이메일 또는 비밀번호가 올바르지 않습니다."),
    USER_DUPLICATE_EMAIL("USER_409", CONFLICT, "이미 사용 중인 이메일입니다.");

    private final String code;
    private final int httpStatus;
    private final String message;
}
