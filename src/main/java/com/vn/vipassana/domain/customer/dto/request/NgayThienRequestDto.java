package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho NgayThien
 */
@Data
@AllArgsConstructor
public class NgayThienRequestDto {
    private Date ngay;
    private String thu;
}
