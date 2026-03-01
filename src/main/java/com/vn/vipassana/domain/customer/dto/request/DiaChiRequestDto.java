package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho DiaChi
 */
@Data
@AllArgsConstructor
public class DiaChiRequestDto {
    private String tenDiaChi;
    private String chiTiet;
}
