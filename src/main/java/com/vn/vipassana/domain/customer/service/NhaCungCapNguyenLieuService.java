package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.NhaCungCapNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhaCungCapNguyenLieuResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho NhaCungCapNguyenLieu
 */
public interface NhaCungCapNguyenLieuService {
    
    NhaCungCapNguyenLieuResponseDto create(NhaCungCapNguyenLieuRequestDto dto);
    
    NhaCungCapNguyenLieuResponseDto update(String id, NhaCungCapNguyenLieuRequestDto dto);
    
    Optional<NhaCungCapNguyenLieuResponseDto> getById(String id);
    
    PageDto<NhaCungCapNguyenLieuResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
