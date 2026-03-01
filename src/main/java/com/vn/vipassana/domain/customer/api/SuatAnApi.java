package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.request.SuatAnRequestDto;
import com.vn.vipassana.domain.customer.dto.response.SuatAnResponseDto;
import com.vn.vipassana.domain.customer.service.SuatAnService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

/**
 * API controller cho Suất ăn
 */
@RestController
@RequestMapping("/api/v1/suat-an")
@RequiredArgsConstructor
public class SuatAnApi {
    
    private final SuatAnService service;
    
    /**
     * Lấy tất cả Suất ăn với phân trang
     */
    @GetMapping
    public ResponseEntity<PageDto<SuatAnResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageDto<SuatAnResponseDto> result = service.getAll(pageNumber, pageSize);
        return ResponseEntity.ok(result);
    }
    
    /**
     * Lấy Suất ăn theo ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<SuatAnResponseDto> getById(@PathVariable String id) {
        Optional<SuatAnResponseDto> result = service.getById(id);
        return result.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    /**
     * Tạo mới Suất ăn
     */
    @PostMapping
    public ResponseEntity<SuatAnResponseDto> create(
            @RequestBody SuatAnRequestDto dto) {
        SuatAnResponseDto result = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
    
    /**
     * Cập nhật Suất ăn
     */
    @PutMapping("/{id}")
    public ResponseEntity<SuatAnResponseDto> update(
            @PathVariable String id,
            @RequestBody SuatAnRequestDto dto) {
        SuatAnResponseDto result = service.update(id, dto);
        if (result != null) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Xóa Suất ăn
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
