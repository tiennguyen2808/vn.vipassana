package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho Mua
 */
@Data
@AllArgsConstructor
public class MuaResponseDto {
    private String ma;
    private String tenMua;
    private String moTa;
}
