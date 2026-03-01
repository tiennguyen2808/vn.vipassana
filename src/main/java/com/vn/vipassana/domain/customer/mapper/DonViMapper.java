package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.DonVi;
import com.vn.vipassana.domain.customer.dto.request.DonViRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DonViResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho DonVi
 */
@Mapper(componentModel = "spring")
public interface DonViMapper {
    
    DonVi requestDtoToEntity(DonViRequestDto dto);
    
    DonViResponseDto entityToResponseDto(DonVi entity);
    
    void updateEntityFromDto(DonViRequestDto dto, @MappingTarget DonVi entity);
}
