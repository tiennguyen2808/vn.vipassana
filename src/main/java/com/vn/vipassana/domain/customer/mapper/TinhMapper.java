package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.Tinh;
import com.vn.vipassana.domain.customer.dto.request.TinhRequestDto;
import com.vn.vipassana.domain.customer.dto.response.TinhResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho Tinh
 */
@Mapper(componentModel = "spring")
public interface TinhMapper {
    
    Tinh requestDtoToEntity(TinhRequestDto dto);
    
    TinhResponseDto entityToResponseDto(Tinh entity);
    
    void updateEntityFromDto(TinhRequestDto dto, @MappingTarget Tinh entity);
}
