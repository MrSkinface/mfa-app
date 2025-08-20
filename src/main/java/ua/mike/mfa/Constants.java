package ua.mike.mfa;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Constants {

    @UtilityClass
    public static class Header {
        public static final String X_ADMIN_TOKEN = "x-admin-token";
        public static final String X_MFA_CODE = "x-mfa-code";
    }
}