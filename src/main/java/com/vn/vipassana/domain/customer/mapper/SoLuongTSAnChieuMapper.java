package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.SoLuongTSAnChieu;
import com.vn.vipassana.domain.customer.dto.request.SoLuongTSAnChieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.SoLuongTSAnChieuResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho SoLuongTSAnChieu
 */
@Mapper(componentModel = "spring")
public interface SoLuongTSAnChieuMapper {
    
    SoLuongTSAnChieu requestDtoToEntity(SoLuongTSAnChieuRequestDto dto);
    
    SoLuongTSAnChieuResponseDto entityToResponseDto(SoLuongTSAnChieu entity);
    
    void updateEntityFromDto(SoLuongTSAnChieuRequestDto dto, @MappingTarget SoLuongTSAnChieu entity);
}
