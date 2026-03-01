package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.NgayThienRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NgayThienResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho NgayThien
 */
public interface NgayThienService {
    
    NgayThienResponseDto create(NgayThienRequestDto dto);
    
    NgayThienResponseDto update(String id, NgayThienRequestDto dto);
    
    Optional<NgayThienResponseDto> getById(String id);
    
    PageDto<NgayThienResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
