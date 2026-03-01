package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.NhaCungCapRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhaCungCapResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho NhaCungCap
 */
public interface NhaCungCapService {
    
    NhaCungCapResponseDto create(NhaCungCapRequestDto dto);
    
    NhaCungCapResponseDto update(String id, NhaCungCapRequestDto dto);
    
    Optional<NhaCungCapResponseDto> getById(String id);
    
    PageDto<NhaCungCapResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
