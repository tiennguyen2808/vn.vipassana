package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.request.NgayThienSoLuongNguoiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NgayThienSoLuongNguoiResponseDto;
import com.vn.vipassana.domain.customer.service.NgayThienSoLuongNguoiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

/**
 * API controller cho NgayThienSoLuongNguoi
 */
@RestController
@RequestMapping("/api/v1/ngay-thien-so-luong-nguoi")
@RequiredArgsConstructor
public class NgayThienSoLuongNguoiApi {
    
    private final NgayThienSoLuongNguoiService service;
    
    /**
     * Lấy tất cả NgayThienSoLuongNguoi với phân trang
     */
    @GetMapping
    public ResponseEntity<PageDto<NgayThienSoLuongNguoiResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageDto<NgayThienSoLuongNguoiResponseDto> result = service.getAll(pageNumber, pageSize);
        return ResponseEntity.ok(result);
    }
    
    /**
     * Lấy NgayThienSoLuongNguoi theo ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<NgayThienSoLuongNguoiResponseDto> getById(@PathVariable String id) {
        Optional<NgayThienSoLuongNguoiResponseDto> result = service.getById(id);
        return result.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    /**
     * Tạo mới NgayThienSoLuongNguoi
     */
    @PostMapping
    public ResponseEntity<NgayThienSoLuongNguoiResponseDto> create(
            @RequestBody NgayThienSoLuongNguoiRequestDto dto) {
        NgayThienSoLuongNguoiResponseDto result = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
    
    /**
     * Cập nhật NgayThienSoLuongNguoi
     */
    @PutMapping("/{id}")
    public ResponseEntity<NgayThienSoLuongNguoiResponseDto> update(
            @PathVariable String id,
            @RequestBody NgayThienSoLuongNguoiRequestDto dto) {
        NgayThienSoLuongNguoiResponseDto result = service.update(id, dto);
        if (result != null) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Xóa NgayThienSoLuongNguoi
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
