package com.vn.vipassana.common.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

@MappedSuperclass
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public abstract class BaseEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @Column(name = "ma", columnDefinition = "VARCHAR(36)")
    private String ma;
    
    @Column(name = "nguoi_tao")
    private String nguoiTao;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "thoi_gian_tao")
    private Date thoiGianTao;
    
    @Column(name = "nguoi_cap_nhat")
    private String nguoiCapNhat;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "thoi_gian_cap_nhat")
    private Date thoiGianCapNhat;
}
