package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import com.vn.vipassana.common.entity.NhomMonAn;
import java.util.Date;

/**
 * DTO Request cho Mon
 */
@Data
@AllArgsConstructor
public class MonRequestDto {
    private String tenMon;
    private String moTa;
    private NhomMonAn nhomMonAn;
}
