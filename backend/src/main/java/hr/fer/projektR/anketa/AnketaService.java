package hr.fer.projektR.anketa;

import hr.fer.projektR.exception.AnketaNotFoundException;
import hr.fer.projektR.korisnik.Korisnik;
import hr.fer.projektR.korisnik.KorisnikService;
import hr.fer.projektR.pitanje.Pitanje;
import hr.fer.projektR.pitanje.PitanjeService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AnketaService {
    private final AnketaRepository anketaRepository;
    private final KorisnikService korisnikService;
    private final PitanjeService pitanjeService;

    public Anketa getAnketa(Long id) {
        return anketaRepository.findById(id).orElseThrow(
                () -> new AnketaNotFoundException("Anketa ne postoji"));
    }

    @Transactional
    public Anketa kreirajAnketu(AnketaCreateRequest request, Long korisnikId) {
        Korisnik autor = korisnikService.getKorisnikById(korisnikId);

        Anketa anketa = new Anketa(request.naziv(), request.opis(), LocalDateTime.now(),
                request.vrijemeZatvaranja(), pitanjeService.kreirajPitanja(request.pitanja()),
                autor);

        for (Pitanje pitanje : anketa.getPitanja()) {
            pitanje.setAnketa(anketa);
        }

        return anketaRepository.save(anketa);
    }

    public Anketa dohvatiAnketu(Long id) {
        return getAnketa(id);
    }
}
