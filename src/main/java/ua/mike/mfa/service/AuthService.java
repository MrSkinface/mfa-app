package ua.mike.mfa.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.mike.mfa.data.entities.Admin;
import ua.mike.mfa.data.repository.AdminRepository;
import ua.mike.mfa.exception.AdminNotFoundException;
import ua.mike.mfa.exception.NotAcceptableException;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final MfaService mfaService;
    private final JwtService jwtService;

    @Transactional
    public String register(String email, String password, Boolean setupMfa) {
        if (adminRepository.existsByEmail(email)) throw new NotAcceptableException("Email [%s] already exists".formatted(email));
        var registered = adminRepository.save(Admin.builder()
                .email(email)
                .password(passwordEncoder.encode(password))
                .mfa(mfaService.generateSecret(setupMfa))
                .build());
        return jwtService.encode(registered.getId(), registered.getEmail());
    }

    public String authenticate(String email, String password) {
        return adminRepository.findByEmail(email)
                .map(admin -> this.verifyPassword(admin, password))
                .map(admin -> jwtService.encode(admin.getId(), admin.getEmail()))
                .orElseThrow(AdminNotFoundException::new);
    }

    public Admin getMyInfo(Long id, int mfaCode) {
        return adminRepository.findById(id)
                .map(admin -> this.verifyMfa(admin, mfaCode))
                .orElseThrow(AdminNotFoundException::new);
    }

    private Admin verifyMfa(Admin admin, int mfaCode) {
        mfaService.validate(admin.getMfa(), mfaCode);
        return admin;
    }

    private Admin verifyPassword(Admin admin, String password) {
        if (!passwordEncoder.matches(password, admin.getPassword())) throw new NotAcceptableException("Password not acceptable");
        return admin;
    }
}