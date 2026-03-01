package com.vn.vipassana.domain.customer.dto.response;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class CoffeeShopDto implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String mobileNumber;
    private String address;
    private Double longitude;
    private Double latitude;
//    private MenuDto menu;
    private Integer numberOfQueue;
    private Integer sizeQueue;
    private String openTime;
    private String closeTime;
}
