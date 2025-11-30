package dev.chearcode.mapper;

import dev.chearcode.entity.Player;
import dev.chearcode.model.TennisPlayer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ModelEntityPlayerMapper {
    ModelEntityPlayerMapper INSTANCE = Mappers.getMapper(ModelEntityPlayerMapper.class);

    @Mapping(target = "id", ignore = true)
    Player toPlayer(TennisPlayer tennisPlayer);
}
