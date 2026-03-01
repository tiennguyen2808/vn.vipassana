package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.NhaCungCapNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhaCungCapNguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.service.NhaCungCapNguyenLieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/nhacungcapnguyenlieu")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class NhaCungCapNguyenLieuApi {
    private final NhaCungCapNguyenLieuService nhaCungCapNguyenLieuService;

    @GetMapping
    @HasPermission("readNhaCungCapNguyenLieu")
    public ResponseEntity<PageDto<NhaCungCapNguyenLieuResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(nhaCungCapNguyenLieuService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readNhaCungCapNguyenLieu")
    public ResponseEntity<NhaCungCapNguyenLieuResponseDto> getById(@PathVariable String id) {
        return nhaCungCapNguyenLieuService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createNhaCungCapNguyenLieu")
    public ResponseEntity<NhaCungCapNguyenLieuResponseDto> create(@RequestBody NhaCungCapNguyenLieuRequestDto dto) {
        NhaCungCapNguyenLieuResponseDto saved = nhaCungCapNguyenLieuService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateNhaCungCapNguyenLieu")
    public ResponseEntity<NhaCungCapNguyenLieuResponseDto> update(@PathVariable String id, @RequestBody NhaCungCapNguyenLieuRequestDto dto) {
        NhaCungCapNguyenLieuResponseDto updated = nhaCungCapNguyenLieuService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteNhaCungCapNguyenLieu")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        nhaCungCapNguyenLieuService.delete(id);
        return ResponseEntity.ok().build();
    }
}
