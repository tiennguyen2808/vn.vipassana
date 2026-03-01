package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.NguyenLieu;
import com.vn.vipassana.domain.customer.dto.request.NguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NguyenLieuResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho NguyenLieu
 */
@Mapper(componentModel = "spring")
public interface NguyenLieuMapper {
    
    NguyenLieu requestDtoToEntity(NguyenLieuRequestDto dto);
    
    NguyenLieuResponseDto entityToResponseDto(NguyenLieu entity);
    
    void updateEntityFromDto(NguyenLieuRequestDto dto, @MappingTarget NguyenLieu entity);
}
