package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho PhuongXa
 */
@Data
@AllArgsConstructor
public class PhuongXaResponseDto {
    private String ma;
    private String tenPhuongXa;
}
