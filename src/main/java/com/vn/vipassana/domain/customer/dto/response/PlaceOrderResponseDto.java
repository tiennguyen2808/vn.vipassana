package com.vn.vipassana.domain.customer.dto.response;

import lombok.Data;

import java.io.Serializable;

@Data
public class PlaceOrderResponseDto implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String queueId;
    private String status;
    private String createdTime;
}
