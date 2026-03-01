package com.vn.vipassana.domain.customer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO request để tạo hoặc cập nhật VaiTro (Role)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VaiTroRequestDto {
    private String tenVaiTro;
    private String moTa;
}
