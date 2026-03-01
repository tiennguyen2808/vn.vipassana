package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.common.entity.QuyenHan;
import com.vn.vipassana.domain.customer.repository.QuyenHanRepository;
import com.vn.vipassana.domain.customer.mapper.VaiTroMapper;
import com.vn.vipassana.domain.customer.dto.response.QuyenHanDto;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/private/v1/quyenhan")
@RequiredArgsConstructor
public class QuyenHanApi {
    private final QuyenHanRepository quyenHanRepository;
    private final VaiTroMapper vaiTroMapper;

    @GetMapping
    @HasPermission("readQuyenHan")
    public ResponseEntity<List<QuyenHanDto>> getAll() {
        List<QuyenHanDto> quyenHans = quyenHanRepository.findAll()
                .stream()
                .map(vaiTroMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(quyenHans);
    }

    @GetMapping("/{ma}")
    @HasPermission("readQuyenHan")
    public ResponseEntity<QuyenHanDto> getById(@PathVariable String ma) {
        return quyenHanRepository.findById(ma)
                .map(qh -> ResponseEntity.ok(vaiTroMapper.toDto(qh)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createQuyenHan")
    public ResponseEntity<QuyenHanDto> create(@RequestBody QuyenHan quyenHan) {
        QuyenHan saved = quyenHanRepository.save(quyenHan);
        return ResponseEntity.status(HttpStatus.CREATED).body(vaiTroMapper.toDto(saved));
    }

    @PutMapping("/{ma}")
    @HasPermission("updateQuyenHan")
    public ResponseEntity<QuyenHanDto> update(@PathVariable String ma, @RequestBody QuyenHan quyenHan) {
        return quyenHanRepository.findById(ma)
                .map(existing -> {
                    quyenHan.setMa(ma);
                    QuyenHan updated = quyenHanRepository.save(quyenHan);
                    return ResponseEntity.ok(vaiTroMapper.toDto(updated));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{ma}")
    @HasPermission("deleteQuyenHan")
    public ResponseEntity<Void> delete(@PathVariable String ma) {
        if (quyenHanRepository.existsById(ma)) {
            quyenHanRepository.deleteById(ma);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
