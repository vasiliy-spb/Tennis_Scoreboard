package dev.chearcode.mapper;

import dev.chearcode.model.TennisPlayer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DtoModelPlayerMapper {
    DtoModelPlayerMapper INSTANCE = Mappers.getMapper(DtoModelPlayerMapper.class);

    TennisPlayer toTennisPlayer(String name);
}
