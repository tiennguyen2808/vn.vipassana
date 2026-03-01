package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.common.exception.BusinessException;
import com.vn.vipassana.domain.customer.dto.request.PlaceOrderRequestDto;
import com.vn.vipassana.domain.customer.dto.response.PlaceOrderResponseDto;

public interface OrderService {
    PlaceOrderResponseDto placeOrder(PlaceOrderRequestDto requestDto) throws BusinessException;
}
