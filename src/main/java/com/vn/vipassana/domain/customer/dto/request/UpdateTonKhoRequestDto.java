package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

/**
 * DTO Request để cập nhật tồn kho nguyên liệu
 * Update theo maKhoaThien và maNguyenLieu
 */
@Data
@AllArgsConstructor
public class UpdateTonKhoRequestDto {
    private String maKhoaThien;
    private String maNguyenLieu;
    private BigDecimal soLuongNhap30Nguoi;
    private BigDecimal soLuongNhap90Nguoi;
    private BigDecimal tonCuoiKhoa;
    private BigDecimal soLuongNhapDauKhoa;
    private String ghiChu;
}
