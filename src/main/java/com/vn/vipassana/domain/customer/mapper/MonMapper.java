package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.Mon;
import com.vn.vipassana.domain.customer.dto.request.MonRequestDto;
import com.vn.vipassana.domain.customer.dto.response.MonResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho Mon
 */
@Mapper(componentModel = "spring")
public interface MonMapper {
    
    Mon requestDtoToEntity(MonRequestDto dto);
    
    MonResponseDto entityToResponseDto(Mon entity);
    
    void updateEntityFromDto(MonRequestDto dto, @MappingTarget Mon entity);
}
