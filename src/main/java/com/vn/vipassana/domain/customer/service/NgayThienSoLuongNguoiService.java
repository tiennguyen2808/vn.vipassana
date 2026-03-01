package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.request.NgayThienSoLuongNguoiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NgayThienSoLuongNguoiResponseDto;
import java.util.Optional;

/**
 * Service interface cho NgayThienSoLuongNguoi
 */
public interface NgayThienSoLuongNguoiService {
    
    NgayThienSoLuongNguoiResponseDto create(NgayThienSoLuongNguoiRequestDto dto);
    
    NgayThienSoLuongNguoiResponseDto update(String id, NgayThienSoLuongNguoiRequestDto dto);
    
    Optional<NgayThienSoLuongNguoiResponseDto> getById(String id);
    
    PageDto<NgayThienSoLuongNguoiResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
