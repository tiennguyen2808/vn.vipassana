package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho Mua
 */
@Data
@AllArgsConstructor
public class MuaRequestDto {
    private String tenMua;
    private String moTa;
}
