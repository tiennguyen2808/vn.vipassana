package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho NhaCungCap
 */
@Data
@AllArgsConstructor
public class NhaCungCapResponseDto {
    private String ma;
    private String tenNhaCungCap;
    private String sdt;
    private String email;
}
