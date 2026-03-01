package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.MonRequestDto;
import com.vn.vipassana.domain.customer.dto.response.MonResponseDto;
import com.vn.vipassana.domain.customer.service.MonService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/mon")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class MonApi {
    private final MonService monService;

    @GetMapping
    @HasPermission("readMon")
    public ResponseEntity<PageDto<MonResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(monService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readMon")
    public ResponseEntity<MonResponseDto> getById(@PathVariable String id) {
        return monService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createMon")
    public ResponseEntity<MonResponseDto> create(@RequestBody MonRequestDto dto) {
        MonResponseDto saved = monService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateMon")
    public ResponseEntity<MonResponseDto> update(@PathVariable String id, @RequestBody MonRequestDto dto) {
        MonResponseDto updated = monService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteMon")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        monService.delete(id);
        return ResponseEntity.ok().build();
    }
}
