package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho NhaCungCap
 */
@Data
@AllArgsConstructor
public class NhaCungCapRequestDto {
    private String tenNhaCungCap;
    private String sdt;
    private String email;
}
