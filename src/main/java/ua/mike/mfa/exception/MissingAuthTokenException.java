package ua.mike.mfa.exception;

public class MissingAuthTokenException extends AuthenticationException {

    private static final String message = "Missing auth token";

    public MissingAuthTokenException() {
        super(message);
    }
}