package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.NguyenLieuDinhLuongNgayRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NguyenLieuDinhLuongNgayResponseDto;
import com.vn.vipassana.domain.customer.service.NguyenLieuDinhLuongNgayService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/nguyenlieudinhluongngay")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class NguyenLieuDinhLuongNgayApi {
    private final NguyenLieuDinhLuongNgayService nguyenLieuDinhLuongNgayService;

    @GetMapping
    @HasPermission("readNguyenLieuDinhLuongNgay")
    public ResponseEntity<PageDto<NguyenLieuDinhLuongNgayResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(nguyenLieuDinhLuongNgayService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readNguyenLieuDinhLuongNgay")
    public ResponseEntity<NguyenLieuDinhLuongNgayResponseDto> getById(@PathVariable String id) {
        return nguyenLieuDinhLuongNgayService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createNguyenLieuDinhLuongNgay")
    public ResponseEntity<NguyenLieuDinhLuongNgayResponseDto> create(@RequestBody NguyenLieuDinhLuongNgayRequestDto dto) {
        NguyenLieuDinhLuongNgayResponseDto saved = nguyenLieuDinhLuongNgayService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateNguyenLieuDinhLuongNgay")
    public ResponseEntity<NguyenLieuDinhLuongNgayResponseDto> update(@PathVariable String id, @RequestBody NguyenLieuDinhLuongNgayRequestDto dto) {
        NguyenLieuDinhLuongNgayResponseDto updated = nguyenLieuDinhLuongNgayService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteNguyenLieuDinhLuongNgay")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        nguyenLieuDinhLuongNgayService.delete(id);
        return ResponseEntity.ok().build();
    }
}
