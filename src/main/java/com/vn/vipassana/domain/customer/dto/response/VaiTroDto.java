package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VaiTroDto implements Serializable {
    private static final long serialVersionUID = 1L;
    private String ma;
    private String maVaiTro;
    private String tenVaiTro;
    private String moTa;
    private Set<QuyenHanDto> quyenHans;
}
