package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho SoLuongTong
 */
@Data
@AllArgsConstructor
public class SoLuongTongResponseDto {
    private String ma;
    private Double soLuong;
}
