package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho ThucDon
 */
@Data
@AllArgsConstructor
public class ThucDonResponseDto {
    private String ma;
    private String tenThucDon;
    private String moTa;
}
