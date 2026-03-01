package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.common.entity.NguoiDungVaiTro;
import com.vn.vipassana.common.entity.NguoiDung;
import com.vn.vipassana.common.entity.VaiTro;
import com.vn.vipassana.domain.customer.repository.NguoiDungVaiTroRepository;
import com.vn.vipassana.domain.customer.repository.NguoiDungRepository;
import com.vn.vipassana.domain.customer.repository.VaiTroRepository;
import com.vn.vipassana.common.exception.BusinessException;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/private/v1/nguoidung-vaitro")
@RequiredArgsConstructor
public class NguoiDungVaiTroApi {
    private final NguoiDungVaiTroRepository nguoiDungVaiTroRepository;
    private final NguoiDungRepository nguoiDungRepository;
    private final VaiTroRepository vaiTroRepository;

    @GetMapping("/nguoidung/{maNguoiDung}")
    @HasPermission("readNguoiDungVaiTro")
    public ResponseEntity<List<NguoiDungVaiTro>> getRolesByUser(@PathVariable String maNguoiDung) {
        List<NguoiDungVaiTro> userRoles = nguoiDungVaiTroRepository.findByNguoiDungMa(maNguoiDung);
        return ResponseEntity.ok(userRoles);
    }

    @PostMapping
    @HasPermission("createNguoiDungVaiTro")
    public ResponseEntity<NguoiDungVaiTro> assignRoleToUser(
            @RequestParam String maNguoiDung,
            @RequestParam String maVaiTro) throws BusinessException {
        
        NguoiDung nguoiDung = nguoiDungRepository.findById(maNguoiDung)
                .orElseThrow(() -> new BusinessException("User not found"));
        
        VaiTro vaiTro = vaiTroRepository.findById(maVaiTro)
                .orElseThrow(() -> new BusinessException("Role not found"));
        
        NguoiDungVaiTro assignment = new NguoiDungVaiTro();
        assignment.setNguoiDung(nguoiDung);
        assignment.setVaiTro(vaiTro);
        
        NguoiDungVaiTro saved = nguoiDungVaiTroRepository.save(assignment);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{ma}")
    @HasPermission("deleteNguoiDungVaiTro")
    public ResponseEntity<Void> removeRoleFromUser(@PathVariable String ma) {
        if (nguoiDungVaiTroRepository.existsById(ma)) {
            nguoiDungVaiTroRepository.deleteById(ma);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
