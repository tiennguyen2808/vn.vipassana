package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
 * DTO Response cho ThucPhamNhapDauKhoa
 */
@Data
@AllArgsConstructor
public class ThucPhamNhapDauKhoaResponseDto {
    private String ma;
    private String maKhoaThien;
    private Double soLuong;
    private Date ngayNhap;
    private BigDecimal soLuongNhap30Nguoi;
    private BigDecimal soLuongNhap90Nguoi;
    private BigDecimal tonCuoiKhoa;
    private BigDecimal soLuongNhapDauKhoa;
    private String ghiChu;
}
