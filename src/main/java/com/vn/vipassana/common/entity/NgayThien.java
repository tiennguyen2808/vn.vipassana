package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

import java.time.LocalDate;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "NgayThien")
@NoArgsConstructor
@Data
public class NgayThien extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ngay", nullable = false)
    private LocalDate ngay;
    
    @Column(name = "thu")
    private String thu;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_khoa_thien")
    private KhoaThien khoaThien;
}
