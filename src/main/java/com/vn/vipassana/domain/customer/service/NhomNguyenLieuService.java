package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.NhomNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhomNguyenLieuResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho NhomNguyenLieu
 */
public interface NhomNguyenLieuService {
    
    NhomNguyenLieuResponseDto create(NhomNguyenLieuRequestDto dto);
    
    NhomNguyenLieuResponseDto update(String id, NhomNguyenLieuRequestDto dto);
    
    Optional<NhomNguyenLieuResponseDto> getById(String id);
    
    PageDto<NhomNguyenLieuResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
