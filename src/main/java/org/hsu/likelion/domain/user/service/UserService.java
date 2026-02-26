package org.hsu.likelion.domain.user.service;

import org.hsu.likelion.domain.user.web.dto.LoginReq;
import org.hsu.likelion.domain.user.web.dto.LoginRes;
import org.hsu.likelion.domain.user.web.dto.SignupReq;
import org.hsu.likelion.domain.user.web.dto.SignupRes;

public interface UserService {
    // 회원가입
    SignupRes signup(SignupReq req);
    // 로컬 로그인
    LoginRes login(LoginReq req);
}
