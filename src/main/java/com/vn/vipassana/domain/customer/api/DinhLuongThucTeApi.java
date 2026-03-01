package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.DinhLuongThucTeRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DinhLuongThucTeResponseDto;
import com.vn.vipassana.domain.customer.service.DinhLuongThucTeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/dinhluongthucte")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class DinhLuongThucTeApi {
    private final DinhLuongThucTeService dinhLuongThucTeService;

    @GetMapping
    @HasPermission("readDinhLuongThucTe")
    public ResponseEntity<PageDto<DinhLuongThucTeResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(dinhLuongThucTeService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readDinhLuongThucTe")
    public ResponseEntity<DinhLuongThucTeResponseDto> getById(@PathVariable String id) {
        return dinhLuongThucTeService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createDinhLuongThucTe")
    public ResponseEntity<DinhLuongThucTeResponseDto> create(@RequestBody DinhLuongThucTeRequestDto dto) {
        DinhLuongThucTeResponseDto saved = dinhLuongThucTeService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateDinhLuongThucTe")
    public ResponseEntity<DinhLuongThucTeResponseDto> update(@PathVariable String id, @RequestBody DinhLuongThucTeRequestDto dto) {
        DinhLuongThucTeResponseDto updated = dinhLuongThucTeService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteDinhLuongThucTe")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        dinhLuongThucTeService.delete(id);
        return ResponseEntity.ok().build();
    }
}
