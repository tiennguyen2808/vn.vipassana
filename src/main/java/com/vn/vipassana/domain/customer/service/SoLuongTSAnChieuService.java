package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.SoLuongTSAnChieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.SoLuongTSAnChieuResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho SoLuongTSAnChieu
 */
public interface SoLuongTSAnChieuService {
    
    SoLuongTSAnChieuResponseDto create(SoLuongTSAnChieuRequestDto dto);
    
    SoLuongTSAnChieuResponseDto update(String id, SoLuongTSAnChieuRequestDto dto);
    
    Optional<SoLuongTSAnChieuResponseDto> getById(String id);
    
    PageDto<SoLuongTSAnChieuResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
