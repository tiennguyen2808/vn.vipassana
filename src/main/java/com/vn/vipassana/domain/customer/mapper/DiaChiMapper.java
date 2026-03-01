package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.DiaChi;
import com.vn.vipassana.domain.customer.dto.request.DiaChiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DiaChiResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho DiaChi
 */
@Mapper(componentModel = "spring")
public interface DiaChiMapper {
    
    DiaChi requestDtoToEntity(DiaChiRequestDto dto);
    
    DiaChiResponseDto entityToResponseDto(DiaChi entity);
    
    void updateEntityFromDto(DiaChiRequestDto dto, @MappingTarget DiaChi entity);
}
