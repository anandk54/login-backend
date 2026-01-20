package com.login.backend.service.interfaces;

import com.login.backend.dto.RegisterRequestDto;

public interface RegisterService {
    void registerUser(RegisterRequestDto request);
}
