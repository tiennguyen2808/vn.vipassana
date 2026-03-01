package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.SoLuongTong;
import com.vn.vipassana.domain.customer.dto.request.SoLuongTongRequestDto;
import com.vn.vipassana.domain.customer.dto.response.SoLuongTongResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho SoLuongTong
 */
@Mapper(componentModel = "spring")
public interface SoLuongTongMapper {
    
    SoLuongTong requestDtoToEntity(SoLuongTongRequestDto dto);
    
    SoLuongTongResponseDto entityToResponseDto(SoLuongTong entity);
    
    void updateEntityFromDto(SoLuongTongRequestDto dto, @MappingTarget SoLuongTong entity);
}
