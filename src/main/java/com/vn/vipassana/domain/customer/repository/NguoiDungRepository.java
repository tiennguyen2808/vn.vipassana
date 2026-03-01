package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.NguoiDung;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NguoiDungRepository extends JpaRepository<NguoiDung, String> {
    NguoiDung findByMobileNumber(String mobileNumber);
}