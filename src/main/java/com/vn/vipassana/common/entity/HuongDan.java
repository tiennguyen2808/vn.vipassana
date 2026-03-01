package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "HuongDan")
@NoArgsConstructor
@Data
public class HuongDan extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ten_huong_dan", nullable = false)
    private String tenHuongDan;
    
    @Column(name = "mo_ta")
    private String moTa;
}
