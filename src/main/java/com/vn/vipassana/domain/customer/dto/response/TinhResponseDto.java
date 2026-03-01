package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho Tinh
 */
@Data
@AllArgsConstructor
public class TinhResponseDto {
    private String ma;
    private String tenTinh;
}
