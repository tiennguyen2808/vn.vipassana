package com.vn.vipassana.domain.customer.dto.response;

import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class CustomerLoginResponseDto implements Serializable {
    private static final long serialVersionUID = 1L;
    private String token;
    private String expiredAt;
    private String maNguoiDung;
    private String tenNguoiDung;
    private Set<VaiTroDto> vaiTros;
}
