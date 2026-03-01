package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
 * DTO Request cho ThucPhamNhapDauKhoa
 */
@Data
@AllArgsConstructor
public class ThucPhamNhapDauKhoaRequestDto {
    private String maKhoaThien;
    private Double soLuong;
    private Date ngayNhap;
    private BigDecimal soLuongNhap30Nguoi;
    private BigDecimal soLuongNhap90Nguoi;
    private BigDecimal tonCuoiKhoa;
    private BigDecimal soLuongNhapDauKhoa;
    private String ghiChu;
}
