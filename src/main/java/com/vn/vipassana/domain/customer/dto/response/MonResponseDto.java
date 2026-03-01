package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import com.vn.vipassana.common.entity.NhomMonAn;
import java.util.Date;

/**
 * DTO Response cho Mon
 */
@Data
@AllArgsConstructor
public class MonResponseDto {
    private String ma;
    private String tenMon;
    private String moTa;
    private NhomMonAn nhomMonAn;
}
