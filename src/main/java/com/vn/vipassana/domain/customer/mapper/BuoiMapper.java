package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.Buoi;
import com.vn.vipassana.domain.customer.dto.request.BuoiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.BuoiResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho Buoi
 */
@Mapper(componentModel = "spring")
public interface BuoiMapper {
    
    Buoi requestDtoToEntity(BuoiRequestDto dto);
    
    BuoiResponseDto entityToResponseDto(Buoi entity);
    
    void updateEntityFromDto(BuoiRequestDto dto, @MappingTarget Buoi entity);
}
