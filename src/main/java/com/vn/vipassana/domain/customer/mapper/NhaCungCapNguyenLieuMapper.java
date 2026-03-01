package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.NhaCungCapNguyenLieu;
import com.vn.vipassana.domain.customer.dto.request.NhaCungCapNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhaCungCapNguyenLieuResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho NhaCungCapNguyenLieu
 */
@Mapper(componentModel = "spring")
public interface NhaCungCapNguyenLieuMapper {
    
    NhaCungCapNguyenLieu requestDtoToEntity(NhaCungCapNguyenLieuRequestDto dto);
    
    NhaCungCapNguyenLieuResponseDto entityToResponseDto(NhaCungCapNguyenLieu entity);
    
    void updateEntityFromDto(NhaCungCapNguyenLieuRequestDto dto, @MappingTarget NhaCungCapNguyenLieu entity);
}
