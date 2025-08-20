package ua.mike.mfa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import ua.mike.mfa.config.ApplicationProperties;

@SpringBootApplication
@EnableConfigurationProperties({ApplicationProperties.class})
public class MfaApp {

    public static void main(String[] args) {
        SpringApplication.run(MfaApp.class, args);
    }

}