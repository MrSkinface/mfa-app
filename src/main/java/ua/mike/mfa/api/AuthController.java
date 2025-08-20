package ua.mike.mfa.api;

import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.mike.mfa.api.dto.LoginRequest;
import ua.mike.mfa.api.dto.LoginResponse;
import ua.mike.mfa.service.AuthService;

@RestController
@RequiredArgsConstructor
@RequestMapping("auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("register")
    public LoginResponse register(@RequestBody @Validated LoginRequest request) {
        return LoginResponse.builder()
                .token(authService.register(request.email(), request.password(), request.mfa()))
                .build();
    }

    @PostMapping("login")
    public LoginResponse authenticate(@RequestBody @Validated LoginRequest request) {
        return LoginResponse.builder()
                .token(authService.authenticate(request.email(), request.password()))
                .build();
    }
}