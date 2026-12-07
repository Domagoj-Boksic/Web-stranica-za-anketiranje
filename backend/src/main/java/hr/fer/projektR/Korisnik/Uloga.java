package hr.fer.projektR.Korisnik;

import lombok.Getter;

@Getter
public enum Uloga {
    KORISNIK("Korisnik"),
    ADMINISTRATOR("Administrator");

    private final String uloga;

    Uloga(String uloga) {
        this.uloga = uloga;
    }
}
