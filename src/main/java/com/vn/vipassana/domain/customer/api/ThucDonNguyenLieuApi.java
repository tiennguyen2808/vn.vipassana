package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.ThucDonNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.ThucDonNguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.service.ThucDonNguyenLieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/thucdonnguyenlieu")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class ThucDonNguyenLieuApi {
    private final ThucDonNguyenLieuService thucDonNguyenLieuService;

    @GetMapping
    @HasPermission("readThucDonNguyenLieu")
    public ResponseEntity<PageDto<ThucDonNguyenLieuResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(thucDonNguyenLieuService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readThucDonNguyenLieu")
    public ResponseEntity<ThucDonNguyenLieuResponseDto> getById(@PathVariable String id) {
        return thucDonNguyenLieuService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createThucDonNguyenLieu")
    public ResponseEntity<ThucDonNguyenLieuResponseDto> create(@RequestBody ThucDonNguyenLieuRequestDto dto) {
        ThucDonNguyenLieuResponseDto saved = thucDonNguyenLieuService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateThucDonNguyenLieu")
    public ResponseEntity<ThucDonNguyenLieuResponseDto> update(@PathVariable String id, @RequestBody ThucDonNguyenLieuRequestDto dto) {
        ThucDonNguyenLieuResponseDto updated = thucDonNguyenLieuService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteThucDonNguyenLieu")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        thucDonNguyenLieuService.delete(id);
        return ResponseEntity.ok().build();
    }
}
