package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO request cho Suất ăn
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SuatAnRequestDto {
    private Integer at;
    private Integer tsNam;
    private Integer tsNu;
    private Integer phucVu;
    private Integer chua;
    private Integer duPhong;
}
