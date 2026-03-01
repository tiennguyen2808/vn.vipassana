package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.request.SuatAnRequestDto;
import com.vn.vipassana.domain.customer.dto.response.SuatAnResponseDto;
import java.util.Optional;

/**
 * Service interface cho Suất ăn
 */
public interface SuatAnService {
    
    SuatAnResponseDto create(SuatAnRequestDto dto);
    
    SuatAnResponseDto update(String id, SuatAnRequestDto dto);
    
    Optional<SuatAnResponseDto> getById(String id);
    
    PageDto<SuatAnResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
