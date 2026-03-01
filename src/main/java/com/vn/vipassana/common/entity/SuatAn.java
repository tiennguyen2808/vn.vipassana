package com.vn.vipassana.common.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity đại diện cho suất ăn
 */
@Entity
@Table(name = "suat_an")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SuatAn extends BaseEntity {
    
    @Column(name = "at")
    private Integer at;
    
    @Column(name = "ts_nam")
    private Integer tsNam;
    
    @Column(name = "ts_nu")
    private Integer tsNu;
    
    @Column(name = "phuc_vu")
    private Integer phucVu;
    
    @Column(name = "chua")
    private Integer chua;
    
    @Column(name = "du_phong")
    private Integer duPhong;
}
