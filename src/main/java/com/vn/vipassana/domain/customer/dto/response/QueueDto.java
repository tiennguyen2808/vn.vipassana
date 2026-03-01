package com.vn.vipassana.domain.customer.dto.response;

import lombok.Data;

import java.io.Serializable;

@Data
public class QueueDto implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private CoffeeShopDto coffeeShop;
    private Integer size;
    private String createdTime;
    private String expiredTime;
}
