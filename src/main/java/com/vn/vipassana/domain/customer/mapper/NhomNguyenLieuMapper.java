package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.NhomNguyenLieu;
import com.vn.vipassana.domain.customer.dto.request.NhomNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhomNguyenLieuResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho NhomNguyenLieu
 */
@Mapper(componentModel = "spring")
public interface NhomNguyenLieuMapper {
    
    NhomNguyenLieu requestDtoToEntity(NhomNguyenLieuRequestDto dto);
    
    NhomNguyenLieuResponseDto entityToResponseDto(NhomNguyenLieu entity);
    
    void updateEntityFromDto(NhomNguyenLieuRequestDto dto, @MappingTarget NhomNguyenLieu entity);
}
