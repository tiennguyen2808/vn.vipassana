package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho PhanLoai
 */
@Data
@AllArgsConstructor
public class PhanLoaiRequestDto {
    private String tenPhanLoai;
    private String moTa;
}
