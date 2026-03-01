package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.NguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.service.NguyenLieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/nguyenlieu")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class NguyenLieuApi {
    private final NguyenLieuService nguyenLieuService;

    @GetMapping
    @HasPermission("readNguyenLieu")
    public ResponseEntity<PageDto<NguyenLieuResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(nguyenLieuService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readNguyenLieu")
    public ResponseEntity<NguyenLieuResponseDto> getById(@PathVariable String id) {
        return nguyenLieuService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createNguyenLieu")
    public ResponseEntity<NguyenLieuResponseDto> create(@RequestBody NguyenLieuRequestDto dto) {
        NguyenLieuResponseDto saved = nguyenLieuService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateNguyenLieu")
    public ResponseEntity<NguyenLieuResponseDto> update(@PathVariable String id, @RequestBody NguyenLieuRequestDto dto) {
        NguyenLieuResponseDto updated = nguyenLieuService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteNguyenLieu")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        nguyenLieuService.delete(id);
        return ResponseEntity.ok().build();
    }
}
