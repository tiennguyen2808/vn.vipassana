package com.vn.vipassana.domain.customer.api;

import com.vn.vipassana.common.exception.BusinessException;
import com.vn.vipassana.domain.customer.dto.request.NguoidungLoginRequestDto;
import com.vn.vipassana.domain.customer.dto.request.NguoidungRegisterRequestDto;
import com.vn.vipassana.domain.customer.dto.response.CustomerRegisterResponseDto;
import com.vn.vipassana.domain.customer.dto.response.CustomerLoginResponseDto;
import com.vn.vipassana.domain.customer.service.CustomerOAuth2Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public/v1/nguoi-dung")
public class NguoiDungApi {
    @Autowired
    private CustomerOAuth2Service nguoiDungOAuth2Service;

    @PostMapping(value="/register", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CustomerRegisterResponseDto> register(@RequestBody NguoidungRegisterRequestDto registerRequestDto) throws BusinessException {
        return ResponseEntity.ok(nguoiDungOAuth2Service.register(registerRequestDto));
    }

    @PostMapping(value="/login", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CustomerLoginResponseDto> login(@RequestBody NguoidungLoginRequestDto loginRequestDto) throws BusinessException {
        return ResponseEntity.ok(nguoiDungOAuth2Service.login(loginRequestDto));
    }
}
