package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO response cho Ngày thiền - Buổi - Suất ăn
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NgayThienBuoiSuatAnResponseDto {
    private String ma;
    private String maSuatAn;
    private String maNgayThien;
    private String maBuoi;
}
