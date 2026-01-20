package com.login.backend.service;

import com.login.backend.dto.LoginRequestDto;
import com.login.backend.dto.LoginResponseDto;
import com.login.backend.entity.UserEntity;
import com.login.backend.repository.interfaces.UserRepository;
import com.login.backend.service.interfaces.LoginService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotAuthorizedException;
import org.mindrot.jbcrypt.BCrypt;

import java.util.Optional;

@ApplicationScoped
public class LoginServiceImpl implements LoginService {

    @Inject
    private UserRepository userRepository;

    @Inject
    private JwtTokenService jwtTokenService;

    @Override
    public LoginResponseDto login(LoginRequestDto request) {
        Optional<UserEntity> userOpt = userRepository.findByEmail(request.getEmail());
        
        if (userOpt.isEmpty()) {
            throw new NotAuthorizedException("Invalid email or password", "Bearer");
        }

        UserEntity user = userOpt.get();

        if (!BCrypt.checkpw(request.getPassword(), user.getPassword())) {
            throw new NotAuthorizedException("Invalid email or password", "Bearer");
        }

        String token = jwtTokenService.generateToken(user.getEmail());
        long expiresIn = jwtTokenService.getExpirationSeconds();
        
        return new LoginResponseDto(
                token,
                expiresIn,
                user.getEmail()
        );
    }
}
