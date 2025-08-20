package ua.mike.mfa.resolver;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.core.MethodParameter;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;
import ua.mike.mfa.exception.InvalidMfaException;
import ua.mike.mfa.exception.MissingMfaException;

import java.util.Optional;

import static ua.mike.mfa.Constants.Header.X_MFA_CODE;

@Component
@RequiredArgsConstructor
public class MfaResolver implements HandlerMethodArgumentResolver {

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(MfaRequired.class);
    }

    @Override
    public Integer resolveArgument(@NonNull MethodParameter parameter, ModelAndViewContainer mavContainer, @NonNull NativeWebRequest webRequest, WebDataBinderFactory binderFactory) throws Exception {
        return Optional.of((HttpServletRequest)webRequest.getNativeRequest())
                .map(request -> request.getHeader(X_MFA_CODE))
                .map(this::parseMfa)
                .orElseThrow(MissingMfaException::new);
    }

    private int parseMfa(String code) {
        try {
            return Integer.parseInt(code);
        } catch (Exception e) {
            throw new InvalidMfaException(code);
        }
    }
}