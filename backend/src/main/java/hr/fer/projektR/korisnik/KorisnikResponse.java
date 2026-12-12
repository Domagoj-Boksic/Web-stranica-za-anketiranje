package hr.fer.projektR.korisnik;

public record KorisnikResponse(
        Long id,
        String ime,
        String prezime,
        String avatarUrl
) {
}