package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.KhoaThienRequestDto;
import com.vn.vipassana.domain.customer.dto.response.KhoaThienResponseDto;
import com.vn.vipassana.domain.customer.service.KhoaThienService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/khoathien")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class KhoaThienApi {
    private final KhoaThienService khoaThienService;

    @GetMapping
    @HasPermission("readKhoaThien")
    public ResponseEntity<PageDto<KhoaThienResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(khoaThienService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readKhoaThien")
    public ResponseEntity<KhoaThienResponseDto> getById(@PathVariable String id) {
        return khoaThienService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createKhoaThien")
    public ResponseEntity<KhoaThienResponseDto> create(@RequestBody KhoaThienRequestDto dto) {
        KhoaThienResponseDto saved = khoaThienService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateKhoaThien")
    public ResponseEntity<KhoaThienResponseDto> update(@PathVariable String id, @RequestBody KhoaThienRequestDto dto) {
        KhoaThienResponseDto updated = khoaThienService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteKhoaThien")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        khoaThienService.delete(id);
        return ResponseEntity.ok().build();
    }
}
