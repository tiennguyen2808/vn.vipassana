package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.NgayThienRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NgayThienResponseDto;
import com.vn.vipassana.domain.customer.service.NgayThienService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/ngaythien")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class NgayThienApi {
    private final NgayThienService ngayThienService;

    @GetMapping
    @HasPermission("readNgayThien")
    public ResponseEntity<PageDto<NgayThienResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(ngayThienService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readNgayThien")
    public ResponseEntity<NgayThienResponseDto> getById(@PathVariable String id) {
        return ngayThienService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createNgayThien")
    public ResponseEntity<NgayThienResponseDto> create(@RequestBody NgayThienRequestDto dto) {
        NgayThienResponseDto saved = ngayThienService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateNgayThien")
    public ResponseEntity<NgayThienResponseDto> update(@PathVariable String id, @RequestBody NgayThienRequestDto dto) {
        NgayThienResponseDto updated = ngayThienService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteNgayThien")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        ngayThienService.delete(id);
        return ResponseEntity.ok().build();
    }
}
