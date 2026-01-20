package com.login.backend.service.interfaces;

import com.login.backend.dto.LoginRequestDto;
import com.login.backend.dto.LoginResponseDto;

public interface LoginService {
    LoginResponseDto login(LoginRequestDto request);
}
