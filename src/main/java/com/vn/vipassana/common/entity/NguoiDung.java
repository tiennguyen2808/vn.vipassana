package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;


@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "NguoiDung")
@NoArgsConstructor
@Data
public class NguoiDung extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(unique = true)
    private String mobileNumber;
    @Column
    private String password;
    @Column
    private String name;
    @Column
    private String address;

    @OneToMany(mappedBy = "nguoiDung", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private Set<NguoiDungVaiTro> vaiTros = new HashSet<>();
}
