package org.hsu.likelion.global.jwt;

import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import org.hsu.likelion.domain.user.entity.UserRole;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JwtTokenProvider {

    private final Key key;

    @Value("${jwt.access.expiration}")
    private long accessExpiration;

    private static final String CLAIM_ROLE = "role";

    public String createAccessToken(String userId, UserRole role) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + accessExpiration);

        return Jwts.builder()
                .subject(userId)
                .issuedAt(now)
                .expiration(expiry)
                .claim(CLAIM_ROLE, role.name())
                .signWith(key)
                .compact();
    }
}
