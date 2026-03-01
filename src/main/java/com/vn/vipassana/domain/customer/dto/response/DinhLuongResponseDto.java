package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho DinhLuong
 */
@Data
@AllArgsConstructor
public class DinhLuongResponseDto {
    private String ma;
    private Double soLuong;
}
