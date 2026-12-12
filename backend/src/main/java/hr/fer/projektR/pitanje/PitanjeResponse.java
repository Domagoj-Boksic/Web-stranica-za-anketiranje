package hr.fer.projektR.pitanje;

import hr.fer.projektR.odgovor.OdgovorResponse;

import java.util.List;

public record PitanjeResponse(
        Long id,
        String tekst,
        Integer redniBroj,
        Boolean obvezno,
        VrstaPitanja vrstaPitanja,
        List<OdgovorResponse> ponudeniOdgovori
) {
}
