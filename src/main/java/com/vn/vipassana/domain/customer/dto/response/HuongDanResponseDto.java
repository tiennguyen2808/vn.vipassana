package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho HuongDan
 */
@Data
@AllArgsConstructor
public class HuongDanResponseDto {
    private String ma;
    private String tenHuongDan;
    private String moTa;
}
