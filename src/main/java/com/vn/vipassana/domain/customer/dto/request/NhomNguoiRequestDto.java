package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho NhomNguoi
 */
@Data
@AllArgsConstructor
public class NhomNguoiRequestDto {
    private String tenNhomNguoi;
    private String moTa;
}
