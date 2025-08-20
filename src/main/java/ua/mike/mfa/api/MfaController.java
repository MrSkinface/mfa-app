package ua.mike.mfa.api;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ua.mike.mfa.config.auth.AdminPrincipal;
import ua.mike.mfa.service.MfaService;

@RestController
@RequiredArgsConstructor
@RequestMapping("mfa")
@PreAuthorize("isAuthenticated()")
public class MfaController {

    private final MfaService mfaService;

    @GetMapping("qr")
    public ResponseEntity<Resource> qr(@AuthenticationPrincipal AdminPrincipal principal) {
        var qr = mfaService.generateQr(principal.id());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=qr.png")
                .contentType(MediaType.IMAGE_PNG)
                .body(qr);
    }

    @PatchMapping("enable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void enableMfa(@AuthenticationPrincipal AdminPrincipal principal) {
        // todo
    }

    @PatchMapping("disable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void disableMfa(@AuthenticationPrincipal AdminPrincipal principal) {
        // todo
    }
}