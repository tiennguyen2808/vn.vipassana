package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.request.NgayThienBuoiSuatAnRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NgayThienBuoiSuatAnResponseDto;
import java.util.Optional;

/**
 * Service interface cho Ngày thiền - Buổi - Suất ăn
 */
public interface NgayThienBuoiSuatAnService {
    
    NgayThienBuoiSuatAnResponseDto create(NgayThienBuoiSuatAnRequestDto dto);
    
    NgayThienBuoiSuatAnResponseDto update(String id, NgayThienBuoiSuatAnRequestDto dto);
    
    Optional<NgayThienBuoiSuatAnResponseDto> getById(String id);
    
    PageDto<NgayThienBuoiSuatAnResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
