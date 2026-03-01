package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho DiaDiem
 */
@Data
@AllArgsConstructor
public class DiaDiemResponseDto {
    private String ma;
    private String tenDiaDiem;
    private String diaChi;
}
