package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.TinhRequestDto;
import com.vn.vipassana.domain.customer.dto.response.TinhResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho Tinh
 */
public interface TinhService {
    
    TinhResponseDto create(TinhRequestDto dto);
    
    TinhResponseDto update(String id, TinhRequestDto dto);
    
    Optional<TinhResponseDto> getById(String id);
    
    PageDto<TinhResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
