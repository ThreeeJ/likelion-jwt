package org.hsu.likelion.global.jwt;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.hsu.likelion.domain.user.entity.User;
import org.hsu.likelion.domain.user.entity.UserRole;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenUtil jwtTokenUtil;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        if (SecurityContextHolder.getContext().getAuthentication() == null) { // 인증 정보가 없으면 토큰 검증
            // 토큰 문자열을 추출
            String token = jwtTokenUtil.resolveToken(request);

            try {
                if (token != null) {
                    jwtTokenUtil.validateTokenThrows(token); // 토큰 유효성 검사

                    Authentication authentication = getAuthentication(request, token);

                    SecurityContextHolder.getContext().setAuthentication(authentication); // 인증 정보를 컨텍스트에 저장
                }
            } catch (ExpiredJwtException e) { // 토큰 만료
                request.setAttribute("exception", "EXPIRED_TOKEN");
            } catch (Exception e) { // 그 외 나머지
                request.setAttribute("exception", "INVALID_TOKEN");
            }
        }

        filterChain.doFilter(request, response);
    }

    // 인증 정보 생성
    private Authentication getAuthentication(HttpServletRequest request, String token) {
        Long userId = Long.valueOf(jwtTokenUtil.getUserId(token));
        UserRole role = UserRole.valueOf(jwtTokenUtil.getRole(token));

        // JWT claim으로 User 생성 (principal용, DB 저장 X)
        User tempUser = User.builder()
                .id(userId)
                .role(role)
                .build();
        CustomUserDetails userDetails = new CustomUserDetails(tempUser);

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request)); // 부가 정보 설정

        return authentication;
    }
}
