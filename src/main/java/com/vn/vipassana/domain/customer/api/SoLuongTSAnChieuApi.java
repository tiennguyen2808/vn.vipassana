package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.SoLuongTSAnChieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.SoLuongTSAnChieuResponseDto;
import com.vn.vipassana.domain.customer.service.SoLuongTSAnChieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/soluongtsanchieu")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class SoLuongTSAnChieuApi {
    private final SoLuongTSAnChieuService soLuongTSAnChieuService;

    @GetMapping
    @HasPermission("readSoLuongTSAnChieu")
    public ResponseEntity<PageDto<SoLuongTSAnChieuResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(soLuongTSAnChieuService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readSoLuongTSAnChieu")
    public ResponseEntity<SoLuongTSAnChieuResponseDto> getById(@PathVariable String id) {
        return soLuongTSAnChieuService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createSoLuongTSAnChieu")
    public ResponseEntity<SoLuongTSAnChieuResponseDto> create(@RequestBody SoLuongTSAnChieuRequestDto dto) {
        SoLuongTSAnChieuResponseDto saved = soLuongTSAnChieuService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateSoLuongTSAnChieu")
    public ResponseEntity<SoLuongTSAnChieuResponseDto> update(@PathVariable String id, @RequestBody SoLuongTSAnChieuRequestDto dto) {
        SoLuongTSAnChieuResponseDto updated = soLuongTSAnChieuService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteSoLuongTSAnChieu")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        soLuongTSAnChieuService.delete(id);
        return ResponseEntity.ok().build();
    }
}
