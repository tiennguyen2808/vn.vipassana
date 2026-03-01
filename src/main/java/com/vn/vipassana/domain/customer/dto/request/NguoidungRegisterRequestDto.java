package com.vn.vipassana.domain.customer.dto.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class NguoidungRegisterRequestDto implements Serializable {
    private static final long serialVersionUID = 1L;
    private String clientUuid;
    private String secret;
    private String mobileNumber; // as user name
    private String password;
    private String name;
    private String address;
}
