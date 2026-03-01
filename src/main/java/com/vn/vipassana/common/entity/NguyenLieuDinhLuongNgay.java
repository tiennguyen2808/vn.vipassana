package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

import java.math.BigDecimal;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "NguyenLieu_DinhLuong_Ngay")
@NoArgsConstructor
@Data
public class NguyenLieuDinhLuongNgay extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_nguyen_lieu")
    private NguyenLieu nguyenLieu;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_ngay_thien")
    private NgayThien ngayThien;
}
