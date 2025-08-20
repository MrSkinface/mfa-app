package ua.mike.mfa.exception;

public class MissingMfaException extends AuthenticationException {

    private static final String message = "Missing MFA code";

    public MissingMfaException() {
        super(message);
    }
}