package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "QuyenHan")
@NoArgsConstructor
@Data
public class QuyenHan extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Column(nullable = false, unique = true)
    private String maQuyenHan; // Unique permission identifier

    @Column(nullable = false)
    private String tenQuyenHan;

    @Column
    private String moTa;

    @ManyToMany(mappedBy = "quyenHans", fetch = FetchType.LAZY)
    private Set<VaiTro> vaiTros = new HashSet<>();
}
