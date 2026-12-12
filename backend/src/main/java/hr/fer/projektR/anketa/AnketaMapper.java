package hr.fer.projektR.anketa;

import hr.fer.projektR.pitanje.PitanjeMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {PitanjeMapper.class})
public interface AnketaMapper {
    AnketaResponse toResponse(Anketa anketa);
}
