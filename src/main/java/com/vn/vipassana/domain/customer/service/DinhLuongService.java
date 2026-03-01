package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.DinhLuongRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DinhLuongResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho DinhLuong
 */
public interface DinhLuongService {
    
    DinhLuongResponseDto create(DinhLuongRequestDto dto);
    
    DinhLuongResponseDto update(String id, DinhLuongRequestDto dto);
    
    Optional<DinhLuongResponseDto> getById(String id);
    
    PageDto<DinhLuongResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
