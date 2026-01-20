package com.login.backend.repository.interfaces;

import com.login.backend.entity.UserEntity;

import java.util.Optional;

public interface UserRepository {
    void save(UserEntity userEntity);
    Optional<UserEntity> findByUsername(String username);
    Optional<UserEntity> findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
