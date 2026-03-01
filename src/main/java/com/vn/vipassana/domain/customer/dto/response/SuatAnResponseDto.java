package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO response cho Suất ăn
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SuatAnResponseDto {
    private String ma;
    private Integer at;
    private Integer tsNam;
    private Integer tsNu;
    private Integer phucVu;
    private Integer chua;
    private Integer duPhong;
}
