package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.DonViRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DonViResponseDto;
import com.vn.vipassana.domain.customer.service.DonViService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/donvi")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class DonViApi {
    private final DonViService donViService;

    @GetMapping
    @HasPermission("readDonVi")
    public ResponseEntity<PageDto<DonViResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(donViService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readDonVi")
    public ResponseEntity<DonViResponseDto> getById(@PathVariable String id) {
        return donViService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createDonVi")
    public ResponseEntity<DonViResponseDto> create(@RequestBody DonViRequestDto dto) {
        DonViResponseDto saved = donViService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateDonVi")
    public ResponseEntity<DonViResponseDto> update(@PathVariable String id, @RequestBody DonViRequestDto dto) {
        DonViResponseDto updated = donViService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteDonVi")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        donViService.delete(id);
        return ResponseEntity.ok().build();
    }
}
