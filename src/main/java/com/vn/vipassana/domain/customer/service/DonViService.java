package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.DonViRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DonViResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho DonVi
 */
public interface DonViService {
    
    DonViResponseDto create(DonViRequestDto dto);
    
    DonViResponseDto update(String id, DonViRequestDto dto);
    
    Optional<DonViResponseDto> getById(String id);
    
    PageDto<DonViResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
