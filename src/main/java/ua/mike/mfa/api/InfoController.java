package ua.mike.mfa.api;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.mike.mfa.config.auth.AdminPrincipal;
import ua.mike.mfa.data.entities.Admin;
import ua.mike.mfa.resolver.MfaRequired;
import ua.mike.mfa.service.AuthService;

@RestController
@RequiredArgsConstructor
@RequestMapping("info")
@PreAuthorize("isAuthenticated()")
public class InfoController {

    private final AuthService authService;

    @GetMapping
    public Admin whoAmI(@AuthenticationPrincipal AdminPrincipal principal, @MfaRequired int code) {
        return authService.getMyInfo(principal.id(), code);
    }
}