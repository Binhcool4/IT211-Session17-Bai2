package org.session17.ex02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.session17.ex02.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

