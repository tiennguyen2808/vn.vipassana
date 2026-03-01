package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.request.ThucPhamNhapDauKhoaRequestDto;
import com.vn.vipassana.domain.customer.dto.request.UpdateTonKhoRequestDto;
import com.vn.vipassana.domain.customer.dto.response.ThucPhamNhapDauKhoaResponseDto;
import com.vn.vipassana.domain.customer.dto.response.TonKhoNguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.service.ThucPhamNhapDauKhoaService;
import com.vn.vipassana.domain.customer.service.TonKhoNguyenLieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;

@RestController
@RequestMapping("/api/private/v1/thucphamnhapdaukhoa")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class ThucPhamNhapDauKhoaApi {
    private final ThucPhamNhapDauKhoaService thucPhamNhapDauKhoaService;
    private final TonKhoNguyenLieuService tonKhoNguyenLieuService;

    @GetMapping
    @HasPermission("readThucPhamNhapDauKhoa")
    public ResponseEntity<PageDto<ThucPhamNhapDauKhoaResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(thucPhamNhapDauKhoaService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readThucPhamNhapDauKhoa")
    public ResponseEntity<ThucPhamNhapDauKhoaResponseDto> getById(@PathVariable String id) {
        return thucPhamNhapDauKhoaService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createThucPhamNhapDauKhoa")
    public ResponseEntity<ThucPhamNhapDauKhoaResponseDto> create(@RequestBody ThucPhamNhapDauKhoaRequestDto dto) {
        ThucPhamNhapDauKhoaResponseDto saved = thucPhamNhapDauKhoaService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateThucPhamNhapDauKhoa")
    public ResponseEntity<ThucPhamNhapDauKhoaResponseDto> update(@PathVariable String id, @RequestBody ThucPhamNhapDauKhoaRequestDto dto) {
        ThucPhamNhapDauKhoaResponseDto updated = thucPhamNhapDauKhoaService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteThucPhamNhapDauKhoa")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        thucPhamNhapDauKhoaService.delete(id);
        return ResponseEntity.ok().build();
    }
    
    /**
     * Cập nhật tồn kho theo maKhoaThien và maNguyenLieu
     * PUT /api/private/v1/thucphamnhapdaukhoa/ton-kho/{maKhoaThien}/{maNguyenLieu}
     */
    @PutMapping("/ton-kho/{maKhoaThien}/{maNguyenLieu}")
    @HasPermission("updateThucPhamNhapDauKhoa")
    public ResponseEntity<ThucPhamNhapDauKhoaResponseDto> updateTonKho(
            @PathVariable String maKhoaThien,
            @PathVariable String maNguyenLieu,
            @RequestBody UpdateTonKhoRequestDto dto) {
        ThucPhamNhapDauKhoaResponseDto updated = thucPhamNhapDauKhoaService.updateTonKho(maKhoaThien, maNguyenLieu, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
    
    /**
     * Lấy tồn kho nguyên liệu theo mã khoá thiền
     * GET /api/private/v1/thucphamnhapdaukhoa/ton-kho/{maKhoaThien}
     * @param maKhoaThien mã khoá thiền
     * @param pageNumber số trang (mặc định 0)
     * @param pageSize kích thước trang (mặc định 10)
     * @return Danh sách tồn kho nguyên liệu với paging
     */
    @GetMapping("/ton-kho/{maKhoaThien}")
    @HasPermission("readTonKhoNguyenLieu")
    public ResponseEntity<PageDto<TonKhoNguyenLieuResponseDto>> getTonKho(
            @PathVariable String maKhoaThien,
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageDto<TonKhoNguyenLieuResponseDto> result = tonKhoNguyenLieuService.getTonKhoByKhoaThien(maKhoaThien, pageNumber, pageSize);
        return ResponseEntity.ok(result);
    }
}
