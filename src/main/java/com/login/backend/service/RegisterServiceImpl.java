package com.login.backend.service;

import com.login.backend.converter.UserConverter;
import com.login.backend.dto.RegisterRequestDto;
import com.login.backend.entity.UserEntity;
import com.login.backend.repository.interfaces.UserRepository;
import com.login.backend.service.interfaces.RegisterService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class RegisterServiceImpl implements RegisterService {

    @Inject
    private UserConverter userConverter;

    @Inject
    private UserRepository userRepository;

    @Override
    public void registerUser(RegisterRequestDto request) {
        UserEntity userEntity = userConverter.convertToEntity(request);
        userRepository.save(userEntity);
    }
}
