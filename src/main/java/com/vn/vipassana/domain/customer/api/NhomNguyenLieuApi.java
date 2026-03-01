package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.NhomNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhomNguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.service.NhomNguyenLieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/nhomnguyenlieu")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class NhomNguyenLieuApi {
    private final NhomNguyenLieuService nhomNguyenLieuService;

    @GetMapping
    @HasPermission("readNhomNguyenLieu")
    public ResponseEntity<PageDto<NhomNguyenLieuResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(nhomNguyenLieuService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readNhomNguyenLieu")
    public ResponseEntity<NhomNguyenLieuResponseDto> getById(@PathVariable String id) {
        return nhomNguyenLieuService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createNhomNguyenLieu")
    public ResponseEntity<NhomNguyenLieuResponseDto> create(@RequestBody NhomNguyenLieuRequestDto dto) {
        NhomNguyenLieuResponseDto saved = nhomNguyenLieuService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateNhomNguyenLieu")
    public ResponseEntity<NhomNguyenLieuResponseDto> update(@PathVariable String id, @RequestBody NhomNguyenLieuRequestDto dto) {
        NhomNguyenLieuResponseDto updated = nhomNguyenLieuService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteNhomNguyenLieu")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        nhomNguyenLieuService.delete(id);
        return ResponseEntity.ok().build();
    }
}
