package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.NhomNguoi;
import com.vn.vipassana.domain.customer.dto.request.NhomNguoiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhomNguoiResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho NhomNguoi
 */
@Mapper(componentModel = "spring")
public interface NhomNguoiMapper {
    
    NhomNguoi requestDtoToEntity(NhomNguoiRequestDto dto);
    
    NhomNguoiResponseDto entityToResponseDto(NhomNguoi entity);
    
    void updateEntityFromDto(NhomNguoiRequestDto dto, @MappingTarget NhomNguoi entity);
}
