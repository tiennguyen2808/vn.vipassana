package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO request cho Ngày thiền - Buổi - Suất ăn
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NgayThienBuoiSuatAnRequestDto {
    private String maSuatAn;
    private String maNgayThien;
    private String maBuoi;
}
