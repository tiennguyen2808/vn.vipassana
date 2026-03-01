package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho NguyenLieu
 */
@Data
@AllArgsConstructor
public class NguyenLieuResponseDto {
    private String ma;
    private String tenNguyenLieu;
    private String moTa;
}
