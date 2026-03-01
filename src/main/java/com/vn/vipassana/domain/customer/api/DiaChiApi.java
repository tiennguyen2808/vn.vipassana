package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.DiaChiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DiaChiResponseDto;
import com.vn.vipassana.domain.customer.service.DiaChiService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/diachi")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class DiaChiApi {
    private final DiaChiService diaChiService;

    @GetMapping
    @HasPermission("readDiaChi")
    public ResponseEntity<PageDto<DiaChiResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(diaChiService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readDiaChi")
    public ResponseEntity<DiaChiResponseDto> getById(@PathVariable String id) {
        return diaChiService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createDiaChi")
    public ResponseEntity<DiaChiResponseDto> create(@RequestBody DiaChiRequestDto dto) {
        DiaChiResponseDto saved = diaChiService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateDiaChi")
    public ResponseEntity<DiaChiResponseDto> update(@PathVariable String id, @RequestBody DiaChiRequestDto dto) {
        DiaChiResponseDto updated = diaChiService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteDiaChi")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        diaChiService.delete(id);
        return ResponseEntity.ok().build();
    }
}
