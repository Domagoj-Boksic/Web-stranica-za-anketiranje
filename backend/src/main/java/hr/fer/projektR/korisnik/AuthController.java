package hr.fer.projektR.korisnik;

import hr.fer.projektR.security.AppOidcUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final KorisnikService korisnikService;
    private final KorisnikMapper korisnikMapper;

    @GetMapping("/api/me")
    public KorisnikResponse me(@AuthenticationPrincipal AppOidcUser user) {
        return korisnikMapper.toResponse(korisnikService.getKorisnikById(user.getUserId()));
    }
}

