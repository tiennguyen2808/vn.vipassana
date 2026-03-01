package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.NguyenLieuDinhLuongNgayRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NguyenLieuDinhLuongNgayResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho NguyenLieuDinhLuongNgay
 */
public interface NguyenLieuDinhLuongNgayService {
    
    NguyenLieuDinhLuongNgayResponseDto create(NguyenLieuDinhLuongNgayRequestDto dto);
    
    NguyenLieuDinhLuongNgayResponseDto update(String id, NguyenLieuDinhLuongNgayRequestDto dto);
    
    Optional<NguyenLieuDinhLuongNgayResponseDto> getById(String id);
    
    PageDto<NguyenLieuDinhLuongNgayResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
