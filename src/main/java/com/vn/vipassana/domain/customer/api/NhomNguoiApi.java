package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.domain.customer.dto.request.NhomNguoiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhomNguoiResponseDto;
import com.vn.vipassana.domain.customer.service.NhomNguoiService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import java.util.List;
import com.vn.vipassana.domain.customer.dto.PageDto;

@RestController
@RequestMapping("/api/private/v1/nhomnguoi")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class NhomNguoiApi {
    private final NhomNguoiService nhomNguoiService;

    @GetMapping
    @HasPermission("readNhomNguoi")
    public ResponseEntity<PageDto<NhomNguoiResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(nhomNguoiService.getAll(pageNumber, pageSize));
    }

    @GetMapping("/{id}")
    @HasPermission("readNhomNguoi")
    public ResponseEntity<NhomNguoiResponseDto> getById(@PathVariable String id) {
        return nhomNguoiService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createNhomNguoi")
    public ResponseEntity<NhomNguoiResponseDto> create(@RequestBody NhomNguoiRequestDto dto) {
        NhomNguoiResponseDto saved = nhomNguoiService.create(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateNhomNguoi")
    public ResponseEntity<NhomNguoiResponseDto> update(@PathVariable String id, @RequestBody NhomNguoiRequestDto dto) {
        NhomNguoiResponseDto updated = nhomNguoiService.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteNhomNguoi")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        nhomNguoiService.delete(id);
        return ResponseEntity.ok().build();
    }
}
