package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho NhomNguyenLieu
 */
@Data
@AllArgsConstructor
public class NhomNguyenLieuRequestDto {
    private String tenNhomNguyenLieu;
    private String moTa;
}
