package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho DiaChi
 */
@Data
@AllArgsConstructor
public class DiaChiResponseDto {
    private String ma;
    private String tenDiaChi;
    private String chiTiet;
}
