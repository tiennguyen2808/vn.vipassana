package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.KhoaThienRequestDto;
import com.vn.vipassana.domain.customer.dto.response.KhoaThienResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho KhoaThien
 */
public interface KhoaThienService {
    
    KhoaThienResponseDto create(KhoaThienRequestDto dto);
    
    KhoaThienResponseDto update(String id, KhoaThienRequestDto dto);
    
    Optional<KhoaThienResponseDto> getById(String id);
    
    PageDto<KhoaThienResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
