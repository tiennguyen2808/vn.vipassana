package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.DiaDiemRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DiaDiemResponseDto;
import com.vn.vipassana.domain.customer.service.DiaDiemService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/diadiem")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class DiaDiemApi {
    private final DiaDiemService diaDiemService;

    @GetMapping
    @HasPermission("readDiaDiem")
    public ResponseEntity<PageDto<DiaDiemResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(diaDiemService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readDiaDiem")
    public ResponseEntity<DiaDiemResponseDto> getById(@PathVariable String id) {
        return diaDiemService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createDiaDiem")
    public ResponseEntity<DiaDiemResponseDto> create(@RequestBody DiaDiemRequestDto dto) {
        DiaDiemResponseDto saved = diaDiemService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateDiaDiem")
    public ResponseEntity<DiaDiemResponseDto> update(@PathVariable String id, @RequestBody DiaDiemRequestDto dto) {
        DiaDiemResponseDto updated = diaDiemService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteDiaDiem")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        diaDiemService.delete(id);
        return ResponseEntity.ok().build();
    }
}
