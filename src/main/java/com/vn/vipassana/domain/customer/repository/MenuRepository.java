package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<Menu, Long> {
}