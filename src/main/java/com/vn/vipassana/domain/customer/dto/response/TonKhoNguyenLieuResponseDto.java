package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho Tồn Kho Nguyên Liệu
 */
@Data
@AllArgsConstructor
public class TonKhoNguyenLieuResponseDto {
    private Integer stt;
    private String tenNhaCungCap;
    private String tenPhanLoai;
    private String tenNguyenLieu;
    private String tenDonVi;
    private Double soLuongNhap30Nguoi;
    private Double soLuongNhap90Nguoi;
    private Double tonCuoiKhoa;
    private Double soLuongNhapDauKhoa;
    private String ghiChu;
}
