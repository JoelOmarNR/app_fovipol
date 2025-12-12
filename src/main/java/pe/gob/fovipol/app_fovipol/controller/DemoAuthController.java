package pe.gob.fovipol.app_fovipol.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class DemoAuthController {

    @GetMapping("/public/ping")
    public Map<String, String> publicPing() {
        return Map.of("status", "ok-public");
    }

    @GetMapping("/me")
    public Map<String, Object> me(@AuthenticationPrincipal Jwt jwt) {
        return Map.of(
                "sub", jwt.getSubject(),
                "preferred_username", jwt.getClaim("preferred_username"),
                "email", jwt.getClaim("email"),
                "roles", jwt.getClaimAsMap("realm_access")
        );
    }

    @GetMapping("/admin/secret")
    public Map<String, String> adminOnly(Authentication auth) {
        return Map.of(
                "status", "ok-admin",
                "user", auth.getName()
        );
    }



}
