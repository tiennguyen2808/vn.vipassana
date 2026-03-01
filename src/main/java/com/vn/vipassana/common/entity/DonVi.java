package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "DonVi")
@NoArgsConstructor
@Data
public class DonVi extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ten_don_vi", nullable = false)
    private String tenDonVi;
    
    @Column(name = "ky_hieu")
    private String kyHieu;
}
