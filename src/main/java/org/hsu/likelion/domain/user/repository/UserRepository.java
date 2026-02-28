package org.hsu.likelion.domain.user.repository;

import org.hsu.likelion.domain.user.entity.User;
import org.hsu.likelion.domain.user.entity.UserProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmailAndProvider(String email, UserProvider provider);

    Optional<User> findByEmailAndProvider(String email, UserProvider provider);

    Optional<User> findByProviderAndProviderId(UserProvider provider, String providerId);
}
