package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.ThucDonRequestDto;
import com.vn.vipassana.domain.customer.dto.response.ThucDonResponseDto;
import com.vn.vipassana.domain.customer.service.ThucDonService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/thucdon")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class ThucDonApi {
    private final ThucDonService thucDonService;

    @GetMapping
    @HasPermission("readThucDon")
    public ResponseEntity<PageDto<ThucDonResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(thucDonService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readThucDon")
    public ResponseEntity<ThucDonResponseDto> getById(@PathVariable String id) {
        return thucDonService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createThucDon")
    public ResponseEntity<ThucDonResponseDto> create(@RequestBody ThucDonRequestDto dto) {
        ThucDonResponseDto saved = thucDonService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateThucDon")
    public ResponseEntity<ThucDonResponseDto> update(@PathVariable String id, @RequestBody ThucDonRequestDto dto) {
        ThucDonResponseDto updated = thucDonService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteThucDon")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        thucDonService.delete(id);
        return ResponseEntity.ok().build();
    }
}
