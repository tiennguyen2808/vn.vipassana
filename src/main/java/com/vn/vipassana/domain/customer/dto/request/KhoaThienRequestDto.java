package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho KhoaThien
 */
@Data
@AllArgsConstructor
public class KhoaThienRequestDto {
    private String tenKhoaThien;
    private String moTa;
    private Date ngayBatDau;
    private Date ngayKetThuc;
}
