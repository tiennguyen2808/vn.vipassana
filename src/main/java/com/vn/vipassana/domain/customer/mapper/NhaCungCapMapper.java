package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.NhaCungCap;
import com.vn.vipassana.domain.customer.dto.request.NhaCungCapRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhaCungCapResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho NhaCungCap
 */
@Mapper(componentModel = "spring")
public interface NhaCungCapMapper {
    
    NhaCungCap requestDtoToEntity(NhaCungCapRequestDto dto);
    
    NhaCungCapResponseDto entityToResponseDto(NhaCungCap entity);
    
    void updateEntityFromDto(NhaCungCapRequestDto dto, @MappingTarget NhaCungCap entity);
}
