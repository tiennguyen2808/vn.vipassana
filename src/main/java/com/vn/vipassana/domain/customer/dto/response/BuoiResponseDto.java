package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho Buoi
 */
@Data
@AllArgsConstructor
public class BuoiResponseDto {
    private String ma;
    private String tenBuoi;
    private String moTa;
}
