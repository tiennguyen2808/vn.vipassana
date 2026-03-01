package com.vn.vipassana.domain.customer.dto.response;

import lombok.Data;

import java.io.Serializable;

@Data
public class CustomerRegisterResponseDto implements Serializable {
    private static final long serialVersionUID = 1L;
    private String token;
    private String expiredAt;
}
