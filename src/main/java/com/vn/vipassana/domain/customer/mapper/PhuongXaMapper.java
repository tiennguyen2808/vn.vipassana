package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.PhuongXa;
import com.vn.vipassana.domain.customer.dto.request.PhuongXaRequestDto;
import com.vn.vipassana.domain.customer.dto.response.PhuongXaResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho PhuongXa
 */
@Mapper(componentModel = "spring")
public interface PhuongXaMapper {
    
    PhuongXa requestDtoToEntity(PhuongXaRequestDto dto);
    
    PhuongXaResponseDto entityToResponseDto(PhuongXa entity);
    
    void updateEntityFromDto(PhuongXaRequestDto dto, @MappingTarget PhuongXa entity);
}
