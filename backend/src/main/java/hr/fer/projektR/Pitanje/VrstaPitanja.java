package hr.fer.projektR.Pitanje;

import lombok.Getter;

@Getter
public enum VrstaPitanja {
    OTVORENO("Otvoreno"),
    ZATVORENO("Zatvoreno");

    private final String vrstaPitanja;

    VrstaPitanja(String vrstaPitanja) {
        this.vrstaPitanja = vrstaPitanja;
    }
}
