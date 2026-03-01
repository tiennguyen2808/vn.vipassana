package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho SoLuongTSAnChieu
 */
@Data
@AllArgsConstructor
public class SoLuongTSAnChieuResponseDto {
    private String ma;
    private Double soLuong;
}
