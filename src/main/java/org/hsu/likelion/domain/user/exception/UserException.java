package org.hsu.likelion.domain.user.exception;

import org.hsu.likelion.global.exception.BaseException;
import org.hsu.likelion.global.response.code.BaseResponseCode;

public class UserException extends BaseException {
    public UserException(BaseResponseCode baseResponseCode) {
        super(baseResponseCode);
    }
}
