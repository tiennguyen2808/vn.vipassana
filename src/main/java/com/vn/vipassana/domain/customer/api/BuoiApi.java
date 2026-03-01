package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.BuoiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.BuoiResponseDto;
import com.vn.vipassana.domain.customer.service.BuoiService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/buoi")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class BuoiApi {
    private final BuoiService buoiService;

    @GetMapping
    @HasPermission("readBuoi")
    public ResponseEntity<PageDto<BuoiResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(buoiService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readBuoi")
    public ResponseEntity<BuoiResponseDto> getById(@PathVariable String id) {
        return buoiService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createBuoi")
    public ResponseEntity<BuoiResponseDto> create(@RequestBody BuoiRequestDto dto) {
        BuoiResponseDto saved = buoiService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateBuoi")
    public ResponseEntity<BuoiResponseDto> update(@PathVariable String id, @RequestBody BuoiRequestDto dto) {
        BuoiResponseDto updated = buoiService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteBuoi")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        buoiService.delete(id);
        return ResponseEntity.ok().build();
    }
}
