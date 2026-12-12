package hr.fer.projektR.korisnik;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface KorisnikMapper {
    KorisnikResponse toResponse(Korisnik korisnik);
}
