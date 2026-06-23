package com.inventeron.examseat.service.impl;

import com.inventeron.examseat.dto.LoginRequest;
import com.inventeron.examseat.dto.LoginResponse;
import com.inventeron.examseat.model.User;
import com.inventeron.examseat.repository.UserRepository;
import com.inventeron.examseat.service.AuthService;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;

    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));
        if (!user.getPassword().equals(request.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }
        String token = Base64.getEncoder().encodeToString((user.getUsername() + ":" + user.getRole().name())
                .getBytes(StandardCharsets.UTF_8));
        return new LoginResponse(user.getUsername(), user.getRole(), token);
    }
}
