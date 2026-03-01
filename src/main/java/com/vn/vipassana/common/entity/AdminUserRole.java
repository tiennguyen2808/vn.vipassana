package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;


@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "AdminUserRole")
@NoArgsConstructor
public class AdminUserRole extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id", referencedColumnName = "id")
    private AdminRole role;
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private AdminUser user;
}
