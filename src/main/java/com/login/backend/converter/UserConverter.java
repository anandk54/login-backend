package com.login.backend.converter;

import java.time.LocalDateTime;

import org.mindrot.jbcrypt.BCrypt;

import com.login.backend.dto.RegisterRequestDto;
import com.login.backend.entity.UserEntity;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UserConverter {

    public UserEntity convertToEntity(RegisterRequestDto dto) {
        UserEntity entity = new UserEntity();
        entity.setUsername(dto.getUsername());
        entity.setEmail(dto.getEmail());
        String hashedPassword = BCrypt.hashpw(dto.getPassword(), BCrypt.gensalt());
        entity.setPassword(hashedPassword);
        entity.setCreatedAt(LocalDateTime.now());
        return entity;
    }
}
