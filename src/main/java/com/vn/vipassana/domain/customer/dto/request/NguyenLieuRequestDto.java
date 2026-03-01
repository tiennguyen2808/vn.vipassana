package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho NguyenLieu
 */
@Data
@AllArgsConstructor
public class NguyenLieuRequestDto {
    private String tenNguyenLieu;
    private String moTa;
}
