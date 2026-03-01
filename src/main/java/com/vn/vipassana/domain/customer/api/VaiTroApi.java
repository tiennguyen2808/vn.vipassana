package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.common.entity.VaiTro;
import com.vn.vipassana.domain.customer.repository.VaiTroRepository;
import com.vn.vipassana.domain.customer.mapper.VaiTroMapper;
import com.vn.vipassana.domain.customer.dto.request.VaiTroRequestDto;
import com.vn.vipassana.domain.customer.dto.response.VaiTroResponseDto;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/private/v1/vaitro")
@RequiredArgsConstructor
public class VaiTroApi {
    private final VaiTroRepository vaiTroRepository;
    private final VaiTroMapper vaiTroMapper;

    @GetMapping
    @HasPermission("readVaiTro")
    public ResponseEntity<List<VaiTroResponseDto>> getAll() {
        List<VaiTroResponseDto> vaiTros = vaiTroRepository.findAll()
                .stream()
                .map(vaiTroMapper::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(vaiTros);
    }

    @GetMapping("/{ma}")
    @HasPermission("readVaiTro")
    public ResponseEntity<VaiTroResponseDto> getById(@PathVariable String ma) {
        return vaiTroRepository.findById(ma)
                .map(vt -> ResponseEntity.ok(vaiTroMapper.toResponseDto(vt)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createVaiTro")
    public ResponseEntity<VaiTroResponseDto> create(@RequestBody VaiTroRequestDto requestDto) {
        VaiTro vaiTro = vaiTroMapper.toEntity(requestDto);
        VaiTro saved = vaiTroRepository.save(vaiTro);
        return ResponseEntity.status(HttpStatus.CREATED).body(vaiTroMapper.toResponseDto(saved));
    }

    @PutMapping("/{ma}")
    @HasPermission("updateVaiTro")
    public ResponseEntity<VaiTroResponseDto> update(@PathVariable String ma, @RequestBody VaiTroRequestDto requestDto) {
        return vaiTroRepository.findById(ma)
                .map(existing -> {
                    VaiTro vaiTro = vaiTroMapper.toEntity(requestDto);
                    vaiTro.setMa(ma);
                    VaiTro updated = vaiTroRepository.save(vaiTro);
                    return ResponseEntity.ok(vaiTroMapper.toResponseDto(updated));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{ma}")
    @HasPermission("deleteVaiTro")
    public ResponseEntity<Void> delete(@PathVariable String ma) {
        if (vaiTroRepository.existsById(ma)) {
            vaiTroRepository.deleteById(ma);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
