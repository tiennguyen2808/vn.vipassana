package com.vn.vipassana.common.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity đại diện cho ngày thiền - buổi - suất ăn
 */
@Entity
@Table(name = "NgayThien_Buoi_SuatAn")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NgayThienBuoiSuatAn extends BaseEntity {
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_suat_an", referencedColumnName = "ma")
    private SuatAn suatAn;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_ngay_thien", referencedColumnName = "ma")
    private NgayThien ngayThien;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_buoi", referencedColumnName = "ma")
    private Buoi buoi;
}
