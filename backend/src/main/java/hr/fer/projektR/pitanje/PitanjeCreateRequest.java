package hr.fer.projektR.pitanje;

import hr.fer.projektR.odgovor.OdgovorCreateRequest;

import java.util.List;

public record PitanjeCreateRequest(
        String tekst,
        Integer redniBroj,
        Boolean obvezno,
        VrstaPitanja vrstaPitanja,
        List<OdgovorCreateRequest> ponudeniOdgovori
) {
}
