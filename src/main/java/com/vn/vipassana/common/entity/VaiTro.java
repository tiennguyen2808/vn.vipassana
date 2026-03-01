package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "VaiTro")
@NoArgsConstructor
@Data
public class VaiTro extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Column(nullable = false, unique = true)
    private String maVaiTro; // NMS, QLB, PTB, SC, NA, PTK

    @Column(nullable = false)
    private String tenVaiTro;

    @Column
    private String moTa;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "VaiTroQuyenHan",
            joinColumns = @JoinColumn(name = "maVaiTro", referencedColumnName = "ma"),
            inverseJoinColumns = @JoinColumn(name = "maQuyenHan", referencedColumnName = "ma")
    )
    private Set<QuyenHan> quyenHans = new HashSet<>();
}
