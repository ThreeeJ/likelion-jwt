package org.hsu.likelion.global.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.hsu.likelion.global.response.code.BaseResponseCode;

@Getter
@AllArgsConstructor
public class BaseException extends RuntimeException{
    private final BaseResponseCode baseResponseCode;
}