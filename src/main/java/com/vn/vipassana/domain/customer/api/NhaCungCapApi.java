package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.NhaCungCapRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhaCungCapResponseDto;
import com.vn.vipassana.domain.customer.service.NhaCungCapService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/nhacungcap")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class NhaCungCapApi {
    private final NhaCungCapService nhaCungCapService;

    @GetMapping
    @HasPermission("readNhaCungCap")
    public ResponseEntity<PageDto<NhaCungCapResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(nhaCungCapService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readNhaCungCap")
    public ResponseEntity<NhaCungCapResponseDto> getById(@PathVariable String id) {
        return nhaCungCapService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createNhaCungCap")
    public ResponseEntity<NhaCungCapResponseDto> create(@RequestBody NhaCungCapRequestDto dto) {
        NhaCungCapResponseDto saved = nhaCungCapService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateNhaCungCap")
    public ResponseEntity<NhaCungCapResponseDto> update(@PathVariable String id, @RequestBody NhaCungCapRequestDto dto) {
        NhaCungCapResponseDto updated = nhaCungCapService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteNhaCungCap")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        nhaCungCapService.delete(id);
        return ResponseEntity.ok().build();
    }
}
