package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho NguyenLieuDinhLuongNgay
 */
@Data
@AllArgsConstructor
public class NguyenLieuDinhLuongNgayResponseDto {
    private String ma;
    private Double soLuong;
    private Date ngay;
}
