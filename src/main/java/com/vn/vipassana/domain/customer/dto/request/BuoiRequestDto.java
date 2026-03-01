package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho Buoi
 */
@Data
@AllArgsConstructor
public class BuoiRequestDto {
    private String tenBuoi;
    private String moTa;
}
