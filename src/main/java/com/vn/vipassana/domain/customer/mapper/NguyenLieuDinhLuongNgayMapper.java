package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.NguyenLieuDinhLuongNgay;
import com.vn.vipassana.domain.customer.dto.request.NguyenLieuDinhLuongNgayRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NguyenLieuDinhLuongNgayResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho NguyenLieuDinhLuongNgay
 */
@Mapper(componentModel = "spring")
public interface NguyenLieuDinhLuongNgayMapper {
    
    NguyenLieuDinhLuongNgay requestDtoToEntity(NguyenLieuDinhLuongNgayRequestDto dto);
    
    NguyenLieuDinhLuongNgayResponseDto entityToResponseDto(NguyenLieuDinhLuongNgay entity);
    
    void updateEntityFromDto(NguyenLieuDinhLuongNgayRequestDto dto, @MappingTarget NguyenLieuDinhLuongNgay entity);
}
