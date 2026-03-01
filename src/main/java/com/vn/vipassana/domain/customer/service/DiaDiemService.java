package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.DiaDiemRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DiaDiemResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho DiaDiem
 */
public interface DiaDiemService {
    
    DiaDiemResponseDto create(DiaDiemRequestDto dto);
    
    DiaDiemResponseDto update(String id, DiaDiemRequestDto dto);
    
    Optional<DiaDiemResponseDto> getById(String id);
    
    PageDto<DiaDiemResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
