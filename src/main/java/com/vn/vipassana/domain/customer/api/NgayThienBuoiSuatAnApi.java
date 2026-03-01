package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.request.NgayThienBuoiSuatAnRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NgayThienBuoiSuatAnResponseDto;
import com.vn.vipassana.domain.customer.service.NgayThienBuoiSuatAnService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

/**
 * API controller cho Ngày thiền - Buổi - Suất ăn
 */
@RestController
@RequestMapping("/api/v1/ngay-thien-buoi-suat-an")
@RequiredArgsConstructor
public class NgayThienBuoiSuatAnApi {
    
    private final NgayThienBuoiSuatAnService service;
    
    /**
     * Lấy tất cả Ngày thiền - Buổi - Suất ăn với phân trang
     */
    @GetMapping
    public ResponseEntity<PageDto<NgayThienBuoiSuatAnResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageDto<NgayThienBuoiSuatAnResponseDto> result = service.getAll(pageNumber, pageSize);
        return ResponseEntity.ok(result);
    }
    
    /**
     * Lấy Ngày thiền - Buổi - Suất ăn theo ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<NgayThienBuoiSuatAnResponseDto> getById(@PathVariable String id) {
        Optional<NgayThienBuoiSuatAnResponseDto> result = service.getById(id);
        return result.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    /**
     * Tạo mới Ngày thiền - Buổi - Suất ăn
     */
    @PostMapping
    public ResponseEntity<NgayThienBuoiSuatAnResponseDto> create(
            @RequestBody NgayThienBuoiSuatAnRequestDto dto) {
        NgayThienBuoiSuatAnResponseDto result = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
    
    /**
     * Cập nhật Ngày thiền - Buổi - Suất ăn
     */
    @PutMapping("/{id}")
    public ResponseEntity<NgayThienBuoiSuatAnResponseDto> update(
            @PathVariable String id,
            @RequestBody NgayThienBuoiSuatAnRequestDto dto) {
        NgayThienBuoiSuatAnResponseDto result = service.update(id, dto);
        if (result != null) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Xóa Ngày thiền - Buổi - Suất ăn
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
