package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho DiaDiem
 */
@Data
@AllArgsConstructor
public class DiaDiemRequestDto {
    private String tenDiaDiem;
    private String diaChi;
}
