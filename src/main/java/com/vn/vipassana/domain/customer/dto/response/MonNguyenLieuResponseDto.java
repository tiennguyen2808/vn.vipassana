package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho MonNguyenLieu
 */
@Data
@AllArgsConstructor
public class MonNguyenLieuResponseDto {
    private String ma;
    private Double soLuong;
}
