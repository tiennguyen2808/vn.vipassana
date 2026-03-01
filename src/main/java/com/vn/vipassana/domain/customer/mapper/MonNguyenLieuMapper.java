package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.MonNguyenLieu;
import com.vn.vipassana.domain.customer.dto.request.MonNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.MonNguyenLieuResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho MonNguyenLieu
 */
@Mapper(componentModel = "spring")
public interface MonNguyenLieuMapper {
    
    MonNguyenLieu requestDtoToEntity(MonNguyenLieuRequestDto dto);
    
    MonNguyenLieuResponseDto entityToResponseDto(MonNguyenLieu entity);
    
    void updateEntityFromDto(MonNguyenLieuRequestDto dto, @MappingTarget MonNguyenLieu entity);
}
