package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.DinhLuongThucTe;
import com.vn.vipassana.domain.customer.dto.request.DinhLuongThucTeRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DinhLuongThucTeResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho DinhLuongThucTe
 */
@Mapper(componentModel = "spring")
public interface DinhLuongThucTeMapper {
    
    DinhLuongThucTe requestDtoToEntity(DinhLuongThucTeRequestDto dto);
    
    DinhLuongThucTeResponseDto entityToResponseDto(DinhLuongThucTe entity);
    
    void updateEntityFromDto(DinhLuongThucTeRequestDto dto, @MappingTarget DinhLuongThucTe entity);
}
