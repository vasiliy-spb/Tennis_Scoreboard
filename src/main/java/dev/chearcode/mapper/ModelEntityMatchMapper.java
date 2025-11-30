package dev.chearcode.mapper;

import dev.chearcode.entity.Match;
import dev.chearcode.model.TennisMatch;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(uses = ModelEntityPlayerMapper.class)
public interface ModelEntityMatchMapper {
    ModelEntityMatchMapper INSTANCE = Mappers.getMapper(ModelEntityMatchMapper.class);

    @Mapping(target = "id", ignore = true)
    Match toMatch(TennisMatch tennisMatch);
}
