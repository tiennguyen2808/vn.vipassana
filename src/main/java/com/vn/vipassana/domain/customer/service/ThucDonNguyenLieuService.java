package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.ThucDonNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.ThucDonNguyenLieuResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho ThucDonNguyenLieu
 */
public interface ThucDonNguyenLieuService {
    
    ThucDonNguyenLieuResponseDto create(ThucDonNguyenLieuRequestDto dto);
    
    ThucDonNguyenLieuResponseDto update(String id, ThucDonNguyenLieuRequestDto dto);
    
    Optional<ThucDonNguyenLieuResponseDto> getById(String id);
    
    PageDto<ThucDonNguyenLieuResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
