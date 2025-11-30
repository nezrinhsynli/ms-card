package com.company.ms_card.mapper;

import com.company.ms_card.dao.entity.CardEntity;
import com.company.ms_card.dto.request.CardRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CardMapper {

    CardEntity toEntity(CardRequest cardRequest);

    void updateEntityFromDTO(CardRequest cardRequest, @MappingTarget CardEntity cardEntity);

}
