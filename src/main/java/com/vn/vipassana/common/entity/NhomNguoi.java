package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "NhomNguoi")
@NoArgsConstructor
@Data
public class NhomNguoi extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ten_nhom_nguoi", nullable = false)
    private String tenNhomNguoi;
    
    @Column(name = "mo_ta")
    private String moTa;
}
