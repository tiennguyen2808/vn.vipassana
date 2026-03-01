package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.ThucPhamNhapDauKhoaRequestDto;
import com.vn.vipassana.domain.customer.dto.request.UpdateTonKhoRequestDto;
import com.vn.vipassana.domain.customer.dto.response.ThucPhamNhapDauKhoaResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho ThucPhamNhapDauKhoa
 */
public interface ThucPhamNhapDauKhoaService {
    
    ThucPhamNhapDauKhoaResponseDto create(ThucPhamNhapDauKhoaRequestDto dto);
    
    ThucPhamNhapDauKhoaResponseDto update(String id, ThucPhamNhapDauKhoaRequestDto dto);
    
    Optional<ThucPhamNhapDauKhoaResponseDto> getById(String id);
    
    PageDto<ThucPhamNhapDauKhoaResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
    
    /**
     * Cập nhật tồn kho theo maKhoaThien và maNguyenLieu
     */
    ThucPhamNhapDauKhoaResponseDto updateTonKho(String maKhoaThien, String maNguyenLieu, UpdateTonKhoRequestDto dto);
}
