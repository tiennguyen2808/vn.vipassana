package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.DiaChiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DiaChiResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho DiaChi
 */
public interface DiaChiService {
    
    DiaChiResponseDto create(DiaChiRequestDto dto);
    
    DiaChiResponseDto update(String id, DiaChiRequestDto dto);
    
    Optional<DiaChiResponseDto> getById(String id);
    
    PageDto<DiaChiResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
