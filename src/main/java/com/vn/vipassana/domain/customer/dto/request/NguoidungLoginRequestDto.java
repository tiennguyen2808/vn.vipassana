package com.vn.vipassana.domain.customer.dto.request;

import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class NguoidungLoginRequestDto implements Serializable {
    private static final long serialVersionUID = 1L;
    private String clientUuid;
    private String secret;
    private String mobileNumber;
    private String password;
}
