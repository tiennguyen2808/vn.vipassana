package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.common.exception.BusinessException;
import com.vn.vipassana.domain.customer.dto.request.NguoidungLoginRequestDto;
import com.vn.vipassana.domain.customer.dto.response.CustomerLoginResponseDto;
import com.vn.vipassana.domain.customer.dto.request.NguoidungRegisterRequestDto;
import com.vn.vipassana.domain.customer.dto.response.CustomerRegisterResponseDto;

public interface CustomerOAuth2Service {
    CustomerLoginResponseDto login(NguoidungLoginRequestDto loginRequestDto) throws BusinessException;
    CustomerRegisterResponseDto register(NguoidungRegisterRequestDto registerRequestDto) throws BusinessException;
}
