package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho NgayThien
 */
@Data
@AllArgsConstructor
public class NgayThienResponseDto {
    private String ma;
    private Date ngay;
    private String thu;
}
