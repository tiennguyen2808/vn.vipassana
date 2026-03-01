package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.DinhLuongThucTeRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DinhLuongThucTeResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho DinhLuongThucTe
 */
public interface DinhLuongThucTeService {
    
    DinhLuongThucTeResponseDto create(DinhLuongThucTeRequestDto dto);
    
    DinhLuongThucTeResponseDto update(String id, DinhLuongThucTeRequestDto dto);
    
    Optional<DinhLuongThucTeResponseDto> getById(String id);
    
    PageDto<DinhLuongThucTeResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
