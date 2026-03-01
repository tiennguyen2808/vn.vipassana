package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.MonNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.MonNguyenLieuResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho MonNguyenLieu
 */
public interface MonNguyenLieuService {
    
    MonNguyenLieuResponseDto create(MonNguyenLieuRequestDto dto);
    
    MonNguyenLieuResponseDto update(String id, MonNguyenLieuRequestDto dto);
    
    Optional<MonNguyenLieuResponseDto> getById(String id);
    
    PageDto<MonNguyenLieuResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
