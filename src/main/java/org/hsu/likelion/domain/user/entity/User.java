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

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserTier tier;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    public static User create(String email, String password, String name) {
        return User.builder()
                .email(email)
                .password(password)
                .name(name)
                .tier(UserTier.BRONZE)
                .role(UserRole.USER)
                .build();
    }
}
