package org.hsu.likelion.domain.user.service;

import lombok.RequiredArgsConstructor;
import org.hsu.likelion.domain.user.entity.User;
import org.hsu.likelion.domain.user.entity.UserProvider;
import org.hsu.likelion.domain.user.exception.UserErrorCode;
import org.hsu.likelion.domain.user.exception.UserException;
import org.hsu.likelion.domain.user.repository.UserRepository;
import org.hsu.likelion.domain.user.web.dto.LoginReq;
import org.hsu.likelion.domain.user.web.dto.LoginRes;
import org.hsu.likelion.domain.user.web.dto.SignupReq;
import org.hsu.likelion.domain.user.web.dto.SignupRes;
import org.hsu.likelion.global.jwt.JwtTokenProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public SignupRes signup(SignupReq req) {
        // 이메일 중복 (LOCAL) -> 예외 처리
        if (userRepository.existsByEmailAndProvider(req.getEmail(), UserProvider.LOCAL)) {
            throw new UserException(UserErrorCode.USER_DUPLICATE_EMAIL);
        }

        // 비밀번호 암호화
        String encoded = passwordEncoder.encode(req.getPassword());

        // User 엔티티 생성
        User user = User.createLocal(
                req.getEmail(), encoded, req.getName()
        );

        // DB에 User 저장
        User savedUser = userRepository.save(user);

        // 반환
        return SignupRes.from(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public LoginRes login(LoginReq req) {
        // 이메일 존재 여부 확인 (LOCAL) -> 없으면 예외 처리
        User user = userRepository.findByEmailAndProvider(req.getEmail(), UserProvider.LOCAL)
                .orElseThrow(() -> new UserException(UserErrorCode.USER_LOGIN_FAILED));

        // 비밀번호 비교 -> 틀리면 예외 처리
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new UserException(UserErrorCode.USER_LOGIN_FAILED);
        }

        // 토큰 생성
        String accessToken = jwtTokenProvider.createAccessToken(user.getId().toString(), user.getRole());
        // 반환
        return new LoginRes(accessToken);
    }
}
