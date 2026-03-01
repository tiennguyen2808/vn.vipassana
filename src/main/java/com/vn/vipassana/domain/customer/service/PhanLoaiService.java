package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.PhanLoaiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.PhanLoaiResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho PhanLoai
 */
public interface PhanLoaiService {
    
    PhanLoaiResponseDto create(PhanLoaiRequestDto dto);
    
    PhanLoaiResponseDto update(String id, PhanLoaiRequestDto dto);
    
    Optional<PhanLoaiResponseDto> getById(String id);
    
    PageDto<PhanLoaiResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
