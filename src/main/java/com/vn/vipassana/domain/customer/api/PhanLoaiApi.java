package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.PhanLoaiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.PhanLoaiResponseDto;
import com.vn.vipassana.domain.customer.service.PhanLoaiService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/phanloai")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class PhanLoaiApi {
    private final PhanLoaiService phanLoaiService;

    @GetMapping
    @HasPermission("readPhanLoai")
    public ResponseEntity<PageDto<PhanLoaiResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(phanLoaiService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readPhanLoai")
    public ResponseEntity<PhanLoaiResponseDto> getById(@PathVariable String id) {
        return phanLoaiService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createPhanLoai")
    public ResponseEntity<PhanLoaiResponseDto> create(@RequestBody PhanLoaiRequestDto dto) {
        PhanLoaiResponseDto saved = phanLoaiService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updatePhanLoai")
    public ResponseEntity<PhanLoaiResponseDto> update(@PathVariable String id, @RequestBody PhanLoaiRequestDto dto) {
        PhanLoaiResponseDto updated = phanLoaiService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deletePhanLoai")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        phanLoaiService.delete(id);
        return ResponseEntity.ok().build();
    }
}
