package ua.mike.mfa.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class AdminNotFoundException extends RuntimeException {

    private static final String message = "Admin not found";

    public AdminNotFoundException() {
        super(message);
    }
}