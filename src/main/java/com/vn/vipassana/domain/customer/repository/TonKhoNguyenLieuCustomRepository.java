package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.response.TonKhoNguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.repository.projection.TonKhoNguyenLieuProjection;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Custom Repository Implementation cho Tồn Kho Nguyên Liệu
 * Dùng projection và Spring Data để trả về PageDto<TonKhoNguyenLieuResponseDto>
 */
@Repository
@RequiredArgsConstructor
public class TonKhoNguyenLieuCustomRepository {
    
    private final TonKhoNguyenLieuRepository repository;
    
    /**
     * Lấy tồn kho nguyên liệu theo khoá thiền
     * @param maKhoaThien mã khoá thiền
     * @param pageNumber số trang (0-indexed)
     * @param pageSize kích thước trang
     * @return PageDto chứa danh sách TonKhoNguyenLieuResponseDto
     */
    public PageDto<TonKhoNguyenLieuResponseDto> getTonKhoByKhoaThien(String maKhoaThien, int pageNumber, int pageSize) {
        // Query với projection sử dụng Spring Data paging
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<TonKhoNguyenLieuProjection> projectionPage = repository.getTonKhoByKhoaThien(maKhoaThien, pageable);
        
        // Map projection sang DTO
        List<TonKhoNguyenLieuResponseDto> dtoList = projectionPage.getContent()
                .stream()
                .map(this::mapProjectionToDto)
                .collect(Collectors.toList());
        
        // Build PageDto
        return new PageDto<>(
                dtoList,
                pageNumber,
                pageSize,
                projectionPage.getTotalElements(),
                projectionPage.getTotalPages(),
                projectionPage.isLast()
        );
    }
    
    /**
     * Map projection sang DTO
     */
    private TonKhoNguyenLieuResponseDto mapProjectionToDto(TonKhoNguyenLieuProjection projection) {
        return new TonKhoNguyenLieuResponseDto(
                projection.getStt(),
                projection.getTenNhaCungCap(),
                projection.getTenPhanLoai(),
                projection.getTenNguyenLieu(),
                projection.getTenDonVi(),
                projection.getSoLuongNhap30Nguoi(),
                projection.getSoLuongNhap90Nguoi(),
                projection.getTonCuoiKhoa(),
                projection.getSoLuongNhapDauKhoa(),
                projection.getGhiChu()
        );
    }
}
