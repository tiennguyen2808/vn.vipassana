package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho KhoaThien
 */
@Data
@AllArgsConstructor
public class KhoaThienResponseDto {
    private String ma;
    private String tenKhoaThien;
    private String moTa;
    private Date ngayBatDau;
    private Date ngayKetThuc;
}
