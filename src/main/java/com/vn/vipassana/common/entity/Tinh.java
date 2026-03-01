package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;


@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "Tinh")
@NoArgsConstructor
@Data
public class Tinh extends BaseEntity {
    private static final long serialVersionUID = 1L;
    
    @Column(name = "ten_tinh", nullable = false)
    private String tenTinh;
}
