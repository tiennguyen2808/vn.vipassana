package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "NgayThien_SoLuongNguoi")
@NoArgsConstructor
@Data
public class NgayThienSoLuongNguoi extends BaseEntity {
    private static final long serialVersionUID = 1L;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_so_luong_tong")
    private SoLuongTong soLuongTong;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_so_luong_ts_an_chieu")
    private SoLuongTSAnChieu soLuongTSAnChieu;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_ngay_thien")
    private NgayThien ngayThien;
}
