package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.response.TonKhoNguyenLieuResponseDto;

/**
 * Service interface cho Tồn Kho Nguyên Liệu
 */
public interface TonKhoNguyenLieuService {
    
    /**
     * Lấy tồn kho nguyên liệu theo mã địa điểm khoá thiền
     */
    PageDto<TonKhoNguyenLieuResponseDto> getTonKhoByKhoaThien(String maKhoaThien, int pageNumber, int pageSize);
}
