package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

/**
 * DTO Request cho DonVi
 */
@Data
@AllArgsConstructor
public class DonViRequestDto {
    private String tenDonVi;
    private String kyHieu;
}
