package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.PhanLoai;
import com.vn.vipassana.domain.customer.dto.request.PhanLoaiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.PhanLoaiResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho PhanLoai
 */
@Mapper(componentModel = "spring")
public interface PhanLoaiMapper {
    
    PhanLoai requestDtoToEntity(PhanLoaiRequestDto dto);
    
    PhanLoaiResponseDto entityToResponseDto(PhanLoai entity);
    
    void updateEntityFromDto(PhanLoaiRequestDto dto, @MappingTarget PhanLoai entity);
}
