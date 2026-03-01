package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.Mua;
import com.vn.vipassana.domain.customer.dto.request.MuaRequestDto;
import com.vn.vipassana.domain.customer.dto.response.MuaResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho Mua
 */
@Mapper(componentModel = "spring")
public interface MuaMapper {
    
    Mua requestDtoToEntity(MuaRequestDto dto);
    
    MuaResponseDto entityToResponseDto(Mua entity);
    
    void updateEntityFromDto(MuaRequestDto dto, @MappingTarget Mua entity);
}
