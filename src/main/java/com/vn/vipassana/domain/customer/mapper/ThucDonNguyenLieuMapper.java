package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.ThucDonNguyenLieu;
import com.vn.vipassana.domain.customer.dto.request.ThucDonNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.ThucDonNguyenLieuResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho ThucDonNguyenLieu
 */
@Mapper(componentModel = "spring")
public interface ThucDonNguyenLieuMapper {
    
    ThucDonNguyenLieu requestDtoToEntity(ThucDonNguyenLieuRequestDto dto);
    
    ThucDonNguyenLieuResponseDto entityToResponseDto(ThucDonNguyenLieu entity);
    
    void updateEntityFromDto(ThucDonNguyenLieuRequestDto dto, @MappingTarget ThucDonNguyenLieu entity);
}
