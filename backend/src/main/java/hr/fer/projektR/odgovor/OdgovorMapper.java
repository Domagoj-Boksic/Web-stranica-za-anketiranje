package hr.fer.projektR.odgovor;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OdgovorMapper {
    OdgovorResponse toResponse(Odgovor odgovor);
}
