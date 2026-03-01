package com.vn.vipassana.domain.customer.dto.request;

import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class PlaceOrderRequestDto implements Serializable {
    private static final long serialVersionUID = 1L;
    private Set<Long> itemIds;
    private Long coffeeShopId;
}
