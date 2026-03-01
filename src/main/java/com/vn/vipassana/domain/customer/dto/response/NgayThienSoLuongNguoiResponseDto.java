package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO Response cho NgayThienSoLuongNguoi
 */
@Data
@AllArgsConstructor
public class NgayThienSoLuongNguoiResponseDto {
    private String ma;
    private String maSoLuongTong;
    private String maSoLuongTSAnChieu;
    private String maNgayThien;
}
