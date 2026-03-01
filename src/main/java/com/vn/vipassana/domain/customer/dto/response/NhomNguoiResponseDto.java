package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho NhomNguoi
 */
@Data
@AllArgsConstructor
public class NhomNguoiResponseDto {
    private String ma;
    private String tenNhomNguoi;
    private String moTa;
}
