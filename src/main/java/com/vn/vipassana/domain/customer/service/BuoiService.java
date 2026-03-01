package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.BuoiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.BuoiResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho Buoi
 */
public interface BuoiService {
    
    BuoiResponseDto create(BuoiRequestDto dto);
    
    BuoiResponseDto update(String id, BuoiRequestDto dto);
    
    Optional<BuoiResponseDto> getById(String id);
    
    PageDto<BuoiResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
