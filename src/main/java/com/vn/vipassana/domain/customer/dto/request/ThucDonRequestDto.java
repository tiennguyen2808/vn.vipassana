package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho ThucDon
 */
@Data
@AllArgsConstructor
public class ThucDonRequestDto {
    private String tenThucDon;
    private String moTa;
}
