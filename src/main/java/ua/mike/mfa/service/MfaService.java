package ua.mike.mfa.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;
import com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.warrenstrange.googleauth.IGoogleAuthenticator;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.core.io.InputStreamResource;
import org.springframework.stereotype.Service;
import ua.mike.mfa.config.ApplicationProperties;
import ua.mike.mfa.data.repository.AdminRepository;
import ua.mike.mfa.exception.AdminNotFoundException;
import ua.mike.mfa.exception.InvalidMfaException;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import static com.warrenstrange.googleauth.GoogleAuthenticatorQRGenerator.getOtpAuthTotpURL;

@Service
@RequiredArgsConstructor
public class MfaService {

    private final AdminRepository adminRepository;
    private final ApplicationProperties applicationProperties;
    private final IGoogleAuthenticator authenticator;

    public String generateSecret(Boolean setupMfa) {
        if (setupMfa == null || !setupMfa) return null;
        return authenticator.createCredentials().getKey();
    }

    public void validate(String secret, int code) {
        if (!authenticator.authorize(secret, code)) throw new InvalidMfaException(code);
    }

    public InputStreamResource generateQr(Long adminId) {
        return adminRepository.findById(adminId)
                .map(admin -> generateQr(admin.getEmail(), admin.getMfa()))
                .orElseThrow(AdminNotFoundException::new);
    }

    @SneakyThrows
    private InputStreamResource generateQr(String email, String secret) {

        var totpUrl = getOtpAuthTotpURL(applicationProperties.name(), email, new GoogleAuthenticatorKey.Builder(secret).build());
        var qrCodeWriter = new QRCodeWriter();
        var bitMatrix = qrCodeWriter.encode(totpUrl, BarcodeFormat.QR_CODE, 200, 200, Map.of(EncodeHintType.CHARACTER_SET, StandardCharsets.UTF_8));

        try (var outputStream = new ByteArrayOutputStream()) {
            MatrixToImageWriter.writeToStream(bitMatrix, "png", outputStream);
            return new InputStreamResource(new ByteArrayInputStream(outputStream.toByteArray()));
        }
    }
}
