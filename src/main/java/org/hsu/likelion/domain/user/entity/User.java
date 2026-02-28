package org.hsu.likelion.domain.user.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hsu.likelion.global.entity.BaseEntity;

@Entity
@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "users")
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserProvider provider;

    private String providerId;

    @Column(nullable = false)
    private String email;

    private String password;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserTier tier;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    public static User createLocal(String email, String password, String name) {
        return User.builder()
                .provider(UserProvider.LOCAL)
                .providerId(null)
                .email(email)
                .password(password)
                .name(name)
                .tier(UserTier.BRONZE)
                .role(UserRole.USER)
                .build();
    }

    public static User createOAuth(UserProvider provider, String providerId, String email, String name) {
        return User.builder()
                .provider(provider)
                .providerId(providerId)
                .email(email)
                .password(null)
                .name(name)
                .tier(UserTier.BRONZE)
                .role(UserRole.USER)
                .build();
    }
}
