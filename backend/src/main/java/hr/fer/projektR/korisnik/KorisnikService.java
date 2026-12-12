package hr.fer.projektR.korisnik;

import hr.fer.projektR.exception.KorisnikNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KorisnikService {
    private final KorisnikRepository korisnikRepository;

    public Korisnik getKorisnikById(Long id) {
        return korisnikRepository.findById(id)
                .orElseThrow(() -> new KorisnikNotFoundException("Korisnik ne postoji"));
    }

    public Korisnik getKorisnikBySub(String sub) {
        return korisnikRepository.findBySub(sub)
                .orElseThrow(() -> new KorisnikNotFoundException("Korisnik ne postoji"));
    }
}
