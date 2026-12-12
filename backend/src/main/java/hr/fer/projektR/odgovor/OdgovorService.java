package hr.fer.projektR.odgovor;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OdgovorService {
    private final OdgovorRepository odgovorRepository;

    @Transactional
    public Odgovor kreirajOdgovor(OdgovorCreateRequest request) {
        Odgovor odgovor = new Odgovor(request.redniBroj(), request.tekst());
        return odgovorRepository.save(odgovor);
    }

    @Transactional
    public List<Odgovor> kreirajOdgovore(List<OdgovorCreateRequest> requests) {
        List<Odgovor> odgovori = new ArrayList<>();
        for (OdgovorCreateRequest request : requests) {
            Odgovor odgovor = new Odgovor(request.redniBroj(), request.tekst());
            odgovori.add(odgovor);
        }
        return odgovorRepository.saveAll(odgovori);
    }
}
