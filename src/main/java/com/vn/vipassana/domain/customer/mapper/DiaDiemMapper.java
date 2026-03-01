package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.DiaDiem;
import com.vn.vipassana.domain.customer.dto.request.DiaDiemRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DiaDiemResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho DiaDiem
 */
@Mapper(componentModel = "spring")
public interface DiaDiemMapper {
    
    DiaDiem requestDtoToEntity(DiaDiemRequestDto dto);
    
    DiaDiemResponseDto entityToResponseDto(DiaDiem entity);
    
    void updateEntityFromDto(DiaDiemRequestDto dto, @MappingTarget DiaDiem entity);
}
