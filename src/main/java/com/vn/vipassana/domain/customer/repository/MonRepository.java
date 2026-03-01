package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.Mon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonRepository extends JpaRepository<Mon, String> {
}
