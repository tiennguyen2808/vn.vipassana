package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.response.TonKhoNguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.repository.TonKhoNguyenLieuCustomRepository;
import com.vn.vipassana.domain.customer.service.TonKhoNguyenLieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Service implementation cho Tồn Kho Nguyên Liệu
 * Sử dụng custom repository với native query
 */
@Service
@RequiredArgsConstructor
public class TonKhoNguyenLieuServiceImpl implements TonKhoNguyenLieuService {
    
    private final TonKhoNguyenLieuCustomRepository customRepository;
    
    @Override
    public PageDto<TonKhoNguyenLieuResponseDto> getTonKhoByKhoaThien(String maKhoaThien, int pageNumber, int pageSize) {
        // Gọi custom repository để lấy PageDto<TonKhoNguyenLieuResponseDto> trực tiếp
        return customRepository.getTonKhoByKhoaThien(maKhoaThien, pageNumber, pageSize);
    }
}
