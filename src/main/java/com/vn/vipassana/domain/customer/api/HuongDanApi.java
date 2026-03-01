package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.common.entity.HuongDan;
import com.vn.vipassana.domain.customer.repository.HuongDanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vn.vipassana.interceptor.annotation.HasPermission;

@RestController
@RequestMapping("/api/private/v1/huongdan")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class HuongDanApi {
    private final HuongDanRepository repository;

    @GetMapping
    @HasPermission("readHuongDan")
    public ResponseEntity<java.util.List<HuongDan>> getAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    @HasPermission("readHuongDan")
    public ResponseEntity<HuongDan> getById(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @HasPermission("createHuongDan")
    public ResponseEntity<HuongDan> create(@RequestBody HuongDan huongdan) {
        HuongDan saved = repository.save(huongdan);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @HasPermission("updateHuongDan")
    public ResponseEntity<HuongDan> update(@PathVariable String id, @RequestBody HuongDan huongdan) {
        return repository.findById(id)
                .map(existing -> {
                    huongdan.setMa(id);
                    HuongDan updated = repository.save(huongdan);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @HasPermission("deleteHuongDan")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        repository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
