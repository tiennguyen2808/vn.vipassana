package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.ThucDon;
import com.vn.vipassana.domain.customer.dto.request.ThucDonRequestDto;
import com.vn.vipassana.domain.customer.dto.response.ThucDonResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho ThucDon
 */
@Mapper(componentModel = "spring")
public interface ThucDonMapper {
    
    ThucDon requestDtoToEntity(ThucDonRequestDto dto);
    
    ThucDonResponseDto entityToResponseDto(ThucDon entity);
    
    void updateEntityFromDto(ThucDonRequestDto dto, @MappingTarget ThucDon entity);
}
