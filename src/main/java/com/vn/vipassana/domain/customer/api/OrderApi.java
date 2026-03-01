package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.common.exception.BusinessException;
import com.vn.vipassana.domain.customer.dto.request.PlaceOrderRequestDto;
import com.vn.vipassana.domain.customer.dto.response.PlaceOrderResponseDto;
import com.vn.vipassana.domain.customer.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public/v1/orders")
public class OrderApi {
    @Autowired
    private OrderService orderService;

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PlaceOrderResponseDto> register(@RequestBody PlaceOrderRequestDto placeOrderRequestDto) throws BusinessException {
        return ResponseEntity.ok(orderService.placeOrder(placeOrderRequestDto));
    }
}
