package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "NguoiDungVaiTro")
@NoArgsConstructor
@Data
public class NguoiDungVaiTro extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "maNguoiDung", referencedColumnName = "ma")
    private NguoiDung nguoiDung;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "maVaiTro", referencedColumnName = "ma")
    private VaiTro vaiTro;
}
