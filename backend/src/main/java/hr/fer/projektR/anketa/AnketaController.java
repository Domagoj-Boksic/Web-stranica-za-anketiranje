package hr.fer.projektR.anketa;


import hr.fer.projektR.security.AppOidcUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ankete")
@Validated
public class AnketaController {
    private final AnketaService anketaService;
    private final AnketaMapper anketaMapper;

    @PostMapping("")
    public ResponseEntity<AnketaResponse> kreirajAnketu(
            @Valid
            @RequestBody
            AnketaCreateRequest request,
            @AuthenticationPrincipal AppOidcUser user
    ) {
        Anketa anketa = anketaService.kreirajAnketu(request, user.getUserId());
        URI location = URI.create("/api/ankete/" + anketa.getId());
        return ResponseEntity.created(location).body(anketaMapper.toResponse(anketa));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnketaResponse> dohvatiAnketu(
            @PathVariable
            Long id
    ) {
        return ResponseEntity.ok(anketaMapper.toResponse(anketaService.dohvatiAnketu(id)));
    }


}
