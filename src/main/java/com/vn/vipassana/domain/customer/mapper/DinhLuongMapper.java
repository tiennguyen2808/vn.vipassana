package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.DinhLuong;
import com.vn.vipassana.domain.customer.dto.request.DinhLuongRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DinhLuongResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho DinhLuong
 */
@Mapper(componentModel = "spring")
public interface DinhLuongMapper {
    
    DinhLuong requestDtoToEntity(DinhLuongRequestDto dto);
    
    DinhLuongResponseDto entityToResponseDto(DinhLuong entity);
    
    void updateEntityFromDto(DinhLuongRequestDto dto, @MappingTarget DinhLuong entity);
}
