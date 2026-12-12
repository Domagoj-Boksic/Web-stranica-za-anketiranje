package hr.fer.projektR.pitanje;

import hr.fer.projektR.odgovor.OdgovorMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {OdgovorMapper.class})
public interface PitanjeMapper {
    PitanjeResponse toResponse(Pitanje pitanje);
}
