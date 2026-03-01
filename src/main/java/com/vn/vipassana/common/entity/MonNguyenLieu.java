package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "Mon_NguyenLieu")
@NoArgsConstructor
@Data
public class MonNguyenLieu extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_mon", nullable = false)
    private Mon mon;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_nguyen_lieu", nullable = false)
    private NguyenLieu nguyenLieu;
}
