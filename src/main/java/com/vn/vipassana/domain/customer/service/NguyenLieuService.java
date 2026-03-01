package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.NguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NguyenLieuResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho NguyenLieu
 */
public interface NguyenLieuService {
    
    NguyenLieuResponseDto create(NguyenLieuRequestDto dto);
    
    NguyenLieuResponseDto update(String id, NguyenLieuRequestDto dto);
    
    Optional<NguyenLieuResponseDto> getById(String id);
    
    PageDto<NguyenLieuResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
