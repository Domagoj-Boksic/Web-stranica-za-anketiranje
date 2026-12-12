package hr.fer.projektR.anketa;

import hr.fer.projektR.korisnik.KorisnikResponse;
import hr.fer.projektR.pitanje.PitanjeResponse;

import java.time.LocalDateTime;
import java.util.List;

public record AnketaResponse(
        Long id,
        String naziv,
        String opis,
        LocalDateTime vrijemeKreiranja,
        LocalDateTime vrijemeZatvaranja,
        List<PitanjeResponse> pitanja,
        KorisnikResponse autor
) {
}
