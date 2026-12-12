package hr.fer.projektR.pitanje;

import hr.fer.projektR.exception.PitanjeNotFoundException;
import hr.fer.projektR.odgovor.Odgovor;
import hr.fer.projektR.odgovor.OdgovorService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PitanjeService {
    private final PitanjeRepository pitanjeRepository;
    private final OdgovorService odgovorService;


    public Pitanje getPitanjeById(Long id) {
        return pitanjeRepository.findById(id)
                .orElseThrow(() -> new PitanjeNotFoundException(
                        "Pitanje s ID-om " + id + " nije pronađeno."));
    }

    @Transactional
    public Pitanje kreirajPitanje(PitanjeCreateRequest request) {
        Pitanje pitanje = new Pitanje(request.tekst(), request.redniBroj(), request.obvezno(),
                request.vrstaPitanja(), odgovorService.kreirajOdgovore(request.ponudeniOdgovori()));
        for (Odgovor odgovor : pitanje.getPonudeniOdgovori()) {
            odgovor.setPitanje(pitanje);
        }
        return pitanjeRepository.save(pitanje);
    }

    @Transactional
    public List<Pitanje> kreirajPitanja(List<PitanjeCreateRequest> requests) {
        List<Pitanje> pitanja = new ArrayList<>();
        for (PitanjeCreateRequest request : requests) {
            Pitanje pitanje = new Pitanje(request.tekst(), request.redniBroj(), request.obvezno(),
                    request.vrstaPitanja(),
                    odgovorService.kreirajOdgovore(request.ponudeniOdgovori()));
            pitanja.add(pitanje);
            for (Odgovor odgovor : pitanje.getPonudeniOdgovori()) {
                odgovor.setPitanje(pitanje);
            }
        }
        return pitanjeRepository.saveAll(pitanja);
    }
}
