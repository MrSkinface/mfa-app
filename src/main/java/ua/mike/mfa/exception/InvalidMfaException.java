package ua.mike.mfa.exception;

public class InvalidMfaException extends AuthenticationException {

    private static final String message = "Invalid MFA code: %s";

    public InvalidMfaException(String code) {
        super(message.formatted(code));
    }

    public InvalidMfaException(int code) {
        this(String.valueOf(code));
    }
}