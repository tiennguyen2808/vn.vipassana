package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO response để trả về VaiTro (Role)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VaiTroResponseDto {
    private String ma;
    private String tenVaiTro;
    private String moTa;
    private String nguoiTao;
    private String thoiGianTao;
}
