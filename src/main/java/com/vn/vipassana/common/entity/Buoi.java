package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;


@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "Buoi")
@NoArgsConstructor
@Data
public class Buoi extends BaseEntity {
    private static final long serialVersionUID = 1L;
    
    @Column(name = "ten_buoi", nullable = false)
    private String tenBuoi;
    
    @Column(name = "mo_ta")
    private String moTa;
}
