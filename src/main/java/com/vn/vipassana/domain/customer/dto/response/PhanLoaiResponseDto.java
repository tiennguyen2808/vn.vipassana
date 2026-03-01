package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho PhanLoai
 */
@Data
@AllArgsConstructor
public class PhanLoaiResponseDto {
    private String ma;
    private String tenPhanLoai;
    private String moTa;
}
