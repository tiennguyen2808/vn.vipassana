package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.TinhRequestDto;
import com.vn.vipassana.domain.customer.dto.response.TinhResponseDto;
import com.vn.vipassana.domain.customer.service.TinhService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/tinh")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class TinhApi {
    private final TinhService tinhService;

    @GetMapping
    @HasPermission("readTinh")
    public ResponseEntity<PageDto<TinhResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(tinhService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readTinh")
    public ResponseEntity<TinhResponseDto> getById(@PathVariable String id) {
        return tinhService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createTinh")
    public ResponseEntity<TinhResponseDto> create(@RequestBody TinhRequestDto dto) {
        TinhResponseDto saved = tinhService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateTinh")
    public ResponseEntity<TinhResponseDto> update(@PathVariable String id, @RequestBody TinhRequestDto dto) {
        TinhResponseDto updated = tinhService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteTinh")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        tinhService.delete(id);
        return ResponseEntity.ok().build();
    }
}
