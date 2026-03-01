package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho NguyenLieuDinhLuongNgay
 */
@Data
@AllArgsConstructor
public class NguyenLieuDinhLuongNgayRequestDto {
    private Double soLuong;
    private Date ngay;
}
