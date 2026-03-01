package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;


@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "AdminUser")
@NoArgsConstructor
public class AdminUser extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column
    private String name;
    @Column
    private String description;
}
