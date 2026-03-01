package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.DinhLuongRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DinhLuongResponseDto;
import com.vn.vipassana.domain.customer.service.DinhLuongService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/dinhluong")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class DinhLuongApi {
    private final DinhLuongService dinhLuongService;

    @GetMapping
    @HasPermission("readDinhLuong")
    public ResponseEntity<PageDto<DinhLuongResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(dinhLuongService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readDinhLuong")
    public ResponseEntity<DinhLuongResponseDto> getById(@PathVariable String id) {
        return dinhLuongService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createDinhLuong")
    public ResponseEntity<DinhLuongResponseDto> create(@RequestBody DinhLuongRequestDto dto) {
        DinhLuongResponseDto saved = dinhLuongService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateDinhLuong")
    public ResponseEntity<DinhLuongResponseDto> update(@PathVariable String id, @RequestBody DinhLuongRequestDto dto) {
        DinhLuongResponseDto updated = dinhLuongService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteDinhLuong")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        dinhLuongService.delete(id);
        return ResponseEntity.ok().build();
    }
}
