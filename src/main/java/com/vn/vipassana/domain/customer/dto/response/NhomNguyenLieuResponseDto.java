package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho NhomNguyenLieu
 */
@Data
@AllArgsConstructor
public class NhomNguyenLieuResponseDto {
    private String ma;
    private String tenNhomNguyenLieu;
    private String moTa;
}
