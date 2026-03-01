package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.MonNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.MonNguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.service.MonNguyenLieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/monnguyenlieu")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class MonNguyenLieuApi {
    private final MonNguyenLieuService monNguyenLieuService;

    @GetMapping
    @HasPermission("readMonNguyenLieu")
    public ResponseEntity<PageDto<MonNguyenLieuResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(monNguyenLieuService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readMonNguyenLieu")
    public ResponseEntity<MonNguyenLieuResponseDto> getById(@PathVariable String id) {
        return monNguyenLieuService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createMonNguyenLieu")
    public ResponseEntity<MonNguyenLieuResponseDto> create(@RequestBody MonNguyenLieuRequestDto dto) {
        MonNguyenLieuResponseDto saved = monNguyenLieuService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateMonNguyenLieu")
    public ResponseEntity<MonNguyenLieuResponseDto> update(@PathVariable String id, @RequestBody MonNguyenLieuRequestDto dto) {
        MonNguyenLieuResponseDto updated = monNguyenLieuService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteMonNguyenLieu")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        monNguyenLieuService.delete(id);
        return ResponseEntity.ok().build();
    }
}
