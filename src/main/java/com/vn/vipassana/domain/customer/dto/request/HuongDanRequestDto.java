package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho HuongDan
 */
@Data
@AllArgsConstructor
public class HuongDanRequestDto {
    private String tenHuongDan;
    private String moTa;
}
