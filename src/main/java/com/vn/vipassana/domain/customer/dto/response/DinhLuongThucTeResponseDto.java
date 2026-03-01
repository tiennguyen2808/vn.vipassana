package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho DinhLuongThucTe
 */
@Data
@AllArgsConstructor
public class DinhLuongThucTeResponseDto {
    private String ma;
    private Double soLuong;
}
