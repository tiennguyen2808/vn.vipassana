package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.NgayThien;
import com.vn.vipassana.domain.customer.dto.request.NgayThienRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NgayThienResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho NgayThien
 */
@Mapper(componentModel = "spring")
public interface NgayThienMapper {
    
    NgayThien requestDtoToEntity(NgayThienRequestDto dto);
    
    NgayThienResponseDto entityToResponseDto(NgayThien entity);
    
    void updateEntityFromDto(NgayThienRequestDto dto, @MappingTarget NgayThien entity);
}
