package com.vn.vipassana.domain.customer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuyenHanDto implements Serializable {
    private static final long serialVersionUID = 1L;
    private String ma;
    private String maQuyenHan;
    private String tenQuyenHan;
    private String moTa;
}
