package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.ThucDonRequestDto;
import com.vn.vipassana.domain.customer.dto.response.ThucDonResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho ThucDon
 */
public interface ThucDonService {
    
    ThucDonResponseDto create(ThucDonRequestDto dto);
    
    ThucDonResponseDto update(String id, ThucDonRequestDto dto);
    
    Optional<ThucDonResponseDto> getById(String id);
    
    PageDto<ThucDonResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
