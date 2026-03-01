package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.MonRequestDto;
import com.vn.vipassana.domain.customer.dto.response.MonResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho Mon
 */
public interface MonService {
    
    MonResponseDto create(MonRequestDto dto);
    
    MonResponseDto update(String id, MonRequestDto dto);
    
    Optional<MonResponseDto> getById(String id);
    
    PageDto<MonResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
