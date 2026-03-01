package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.PhuongXaRequestDto;
import com.vn.vipassana.domain.customer.dto.response.PhuongXaResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho PhuongXa
 */
public interface PhuongXaService {
    
    PhuongXaResponseDto create(PhuongXaRequestDto dto);
    
    PhuongXaResponseDto update(String id, PhuongXaRequestDto dto);
    
    Optional<PhuongXaResponseDto> getById(String id);
    
    PageDto<PhuongXaResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
