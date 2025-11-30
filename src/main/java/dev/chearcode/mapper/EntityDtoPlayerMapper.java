package dev.chearcode.mapper;

import dev.chearcode.entity.Player;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface EntityDtoPlayerMapper {
    EntityDtoPlayerMapper INSTANCE = Mappers.getMapper(EntityDtoPlayerMapper.class);

    default String map(Player player) {
        return player != null ? player.getName() : null;
    }
}
