package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {
}