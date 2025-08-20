package ua.mike.mfa.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.stereotype.Service;
import ua.mike.mfa.config.ApplicationProperties;
import ua.mike.mfa.config.auth.AdminPrincipal;
import ua.mike.mfa.exception.NotAcceptableException;

@Service
@RequiredArgsConstructor
public class JwtService {

    private static final String ID_CLAIM = "id";
    private static final String E_MAIL_CLAIM = "email";

    private final ApplicationProperties applicationProperties;

    public String encode(Long id, String email) {
        return JWT.create()
                .withIssuer(applicationProperties.name())
                .withClaim(ID_CLAIM, id)
                .withClaim(E_MAIL_CLAIM, email)
                .sign(Algorithm.none());
    }

    public Authentication decode(String token) {
        try {
            var decoded = JWT.decode(token);
            if (!applicationProperties.name().equals(decoded.getIssuer())) throw new NotAcceptableException("Issuer not acceptable");
            var principal = new AdminPrincipal(decoded.getClaim(ID_CLAIM).asLong(), decoded.getClaim(E_MAIL_CLAIM).asString());
            return new UsernamePasswordAuthenticationToken(principal, token, AuthorityUtils.createAuthorityList());
        } catch (JWTVerificationException e) {
            throw new NotAcceptableException("JWT token not acceptable");
        }
    }
}