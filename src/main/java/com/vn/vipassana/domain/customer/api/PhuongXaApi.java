package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.PhuongXaRequestDto;
import com.vn.vipassana.domain.customer.dto.response.PhuongXaResponseDto;
import com.vn.vipassana.domain.customer.service.PhuongXaService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/phuongxa")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class PhuongXaApi {
    private final PhuongXaService phuongXaService;

    @GetMapping
    @HasPermission("readPhuongXa")
    public ResponseEntity<PageDto<PhuongXaResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(phuongXaService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readPhuongXa")
    public ResponseEntity<PhuongXaResponseDto> getById(@PathVariable String id) {
        return phuongXaService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createPhuongXa")
    public ResponseEntity<PhuongXaResponseDto> create(@RequestBody PhuongXaRequestDto dto) {
        PhuongXaResponseDto saved = phuongXaService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updatePhuongXa")
    public ResponseEntity<PhuongXaResponseDto> update(@PathVariable String id, @RequestBody PhuongXaRequestDto dto) {
        PhuongXaResponseDto updated = phuongXaService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deletePhuongXa")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        phuongXaService.delete(id);
        return ResponseEntity.ok().build();
    }
}
