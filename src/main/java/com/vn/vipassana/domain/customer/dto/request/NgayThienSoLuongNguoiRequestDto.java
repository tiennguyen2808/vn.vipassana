package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO Request cho NgayThienSoLuongNguoi
 */
@Data
@AllArgsConstructor
public class NgayThienSoLuongNguoiRequestDto {
    private String maSoLuongTong;
    private String maSoLuongTSAnChieu;
    private String maNgayThien;
}
