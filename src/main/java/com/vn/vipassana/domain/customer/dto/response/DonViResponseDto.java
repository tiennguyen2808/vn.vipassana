package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Response cho DonVi
 */
@Data
@AllArgsConstructor
public class DonViResponseDto {
    private String ma;
    private String tenDonVi;
    private String kyHieu;
}
