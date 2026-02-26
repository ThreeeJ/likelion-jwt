package org.hsu.likelion.domain.user.web.controller;

import lombok.RequiredArgsConstructor;
import org.hsu.likelion.domain.user.service.UserService;
import org.hsu.likelion.domain.user.web.dto.LoginReq;
import org.hsu.likelion.domain.user.web.dto.LoginRes;
import org.hsu.likelion.domain.user.web.dto.SignupReq;
import org.hsu.likelion.domain.user.web.dto.SignupRes;
import org.hsu.likelion.global.response.SuccessResponse;
import org.hsu.likelion.global.response.code.SuccessResponseCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // 회원가입
    @PostMapping("/signup")
    public ResponseEntity<SuccessResponse<SignupRes>> localSignup(
            @RequestBody SignupReq req
    ) {
        SignupRes res = userService.signup(req);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(SuccessResponse.of(res, SuccessResponseCode.SUCCESS_CREATED));
    }

    // 로그인
    @PostMapping("/login")
    public ResponseEntity<SuccessResponse<LoginRes>> localLogin(
            @RequestBody LoginReq req
    ) {
        LoginRes res = userService.login(req);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(SuccessResponse.from(res));
    }
}
