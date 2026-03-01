package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.MuaRequestDto;
import com.vn.vipassana.domain.customer.dto.response.MuaResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho Mua
 */
public interface MuaService {
    
    MuaResponseDto create(MuaRequestDto dto);
    
    MuaResponseDto update(String id, MuaRequestDto dto);
    
    Optional<MuaResponseDto> getById(String id);
    
    PageDto<MuaResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
