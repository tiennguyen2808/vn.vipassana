package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.SoLuongTongRequestDto;
import com.vn.vipassana.domain.customer.dto.response.SoLuongTongResponseDto;
import com.vn.vipassana.domain.customer.service.SoLuongTongService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/soluongtong")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class SoLuongTongApi {
    private final SoLuongTongService soLuongTongService;

    @GetMapping
    @HasPermission("readSoLuongTong")
    public ResponseEntity<PageDto<SoLuongTongResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(soLuongTongService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readSoLuongTong")
    public ResponseEntity<SoLuongTongResponseDto> getById(@PathVariable String id) {
        return soLuongTongService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createSoLuongTong")
    public ResponseEntity<SoLuongTongResponseDto> create(@RequestBody SoLuongTongRequestDto dto) {
        SoLuongTongResponseDto saved = soLuongTongService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateSoLuongTong")
    public ResponseEntity<SoLuongTongResponseDto> update(@PathVariable String id, @RequestBody SoLuongTongRequestDto dto) {
        SoLuongTongResponseDto updated = soLuongTongService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteSoLuongTong")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        soLuongTongService.delete(id);
        return ResponseEntity.ok().build();
    }
}
