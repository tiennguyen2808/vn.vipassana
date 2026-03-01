package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.SoLuongTongRequestDto;
import com.vn.vipassana.domain.customer.dto.response.SoLuongTongResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho SoLuongTong
 */
public interface SoLuongTongService {
    
    SoLuongTongResponseDto create(SoLuongTongRequestDto dto);
    
    SoLuongTongResponseDto update(String id, SoLuongTongRequestDto dto);
    
    Optional<SoLuongTongResponseDto> getById(String id);
    
    PageDto<SoLuongTongResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
