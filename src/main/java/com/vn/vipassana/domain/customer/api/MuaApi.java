package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.MuaRequestDto;
import com.vn.vipassana.domain.customer.dto.response.MuaResponseDto;
import com.vn.vipassana.domain.customer.service.MuaService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/mua")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class MuaApi {
    private final MuaService muaService;

    @GetMapping
    @HasPermission("readMua")
    public ResponseEntity<PageDto<MuaResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(muaService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readMua")
    public ResponseEntity<MuaResponseDto> getById(@PathVariable String id) {
        return muaService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createMua")
    public ResponseEntity<MuaResponseDto> create(@RequestBody MuaRequestDto dto) {
        MuaResponseDto saved = muaService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateMua")
    public ResponseEntity<MuaResponseDto> update(@PathVariable String id, @RequestBody MuaRequestDto dto) {
        MuaResponseDto updated = muaService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteMua")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        muaService.delete(id);
        return ResponseEntity.ok().build();
    }
}
