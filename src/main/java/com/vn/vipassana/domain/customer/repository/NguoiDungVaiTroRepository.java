package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.NguoiDungVaiTro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NguoiDungVaiTroRepository extends JpaRepository<NguoiDungVaiTro, String> {
    List<NguoiDungVaiTro> findByNguoiDungMa(String maNguoiDung);
}
