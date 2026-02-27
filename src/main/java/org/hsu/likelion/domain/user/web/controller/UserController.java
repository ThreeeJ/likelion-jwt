package org.hsu.likelion.domain.user.web.controller;

import lombok.RequiredArgsConstructor;
import org.hsu.likelion.domain.user.service.UserService;
import org.hsu.likelion.global.jwt.CustomUserDetails;
import org.hsu.likelion.domain.user.web.dto.LoginReq;
import org.hsu.likelion.domain.user.web.dto.LoginRes;
import org.hsu.likelion.domain.user.web.dto.SignupReq;
import org.hsu.likelion.domain.user.web.dto.SignupRes;
import org.hsu.likelion.global.response.SuccessResponse;
import org.hsu.likelion.global.response.code.SuccessResponseCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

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

    // 인증 없이 누구나 접근 가능 (토큰 없어도 됨)
    @GetMapping("/everyone")
    public ResponseEntity<SuccessResponse<Map<String, Object>>> everyone(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        Long userId = userDetails != null ? userDetails.getUser().getId() : null;
        return ResponseEntity.ok(SuccessResponse.from(Map.of(
                "userId", userId != null ? userId : "비로그인",
                "message", "everyone"
        )));
    }

    // 토큰 필요 (인증된 사용자만)
    @GetMapping("/authenticated")
    public ResponseEntity<SuccessResponse<Map<String, Object>>> authenticated(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        return ResponseEntity.ok(SuccessResponse.from(Map.of(
                "userId", userDetails.getUser().getId(),
                "message", "authenticated"
        )));
    }

    // ADMIN만 접근 가능
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse<Map<String, Object>>> admin(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        return ResponseEntity.ok(SuccessResponse.from(Map.of(
                "userId", userDetails.getUser().getId(),
                "message", "Admin"
        )));
    }
}
