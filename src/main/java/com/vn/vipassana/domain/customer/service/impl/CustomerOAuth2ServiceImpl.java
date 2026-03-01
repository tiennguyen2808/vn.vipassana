package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.exception.BusinessException;
import com.vn.vipassana.common.entity.NguoiDung;
import com.vn.vipassana.domain.customer.dto.request.NguoidungLoginRequestDto;
import com.vn.vipassana.domain.customer.dto.response.CustomerLoginResponseDto;
import com.vn.vipassana.domain.customer.repository.ClientRepository;
import com.vn.vipassana.domain.customer.dto.request.NguoidungRegisterRequestDto;
import com.vn.vipassana.domain.customer.dto.response.CustomerRegisterResponseDto;
import com.vn.vipassana.domain.customer.repository.NguoiDungRepository;
import com.vn.vipassana.domain.customer.repository.NguoiDungVaiTroRepository;
import com.vn.vipassana.domain.customer.service.CustomerOAuth2Service;
import com.vn.vipassana.domain.customer.mapper.VaiTroMapper;
import com.vn.vipassana.util.DateUtils;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class CustomerOAuth2ServiceImpl implements CustomerOAuth2Service {
    private final ClientRepository clientRepository;
    private final NguoiDungRepository nguoiDungRepository;
    private final NguoiDungVaiTroRepository nguoiDungVaiTroRepository;
    private final VaiTroMapper vaiTroMapper;

    @Override
    public CustomerLoginResponseDto login(NguoidungLoginRequestDto loginRequestDto) throws BusinessException {
        var clientOptional = clientRepository.findByUuid(loginRequestDto.getClientUuid());
        if (clientOptional.isEmpty()) {
            throw new BusinessException("Invalid client");
        }
        var client = clientOptional.get();
        if (client.getSecret() == null
                || !client.getSecret().equals(loginRequestDto.getSecret())) {
            throw new BusinessException("Invalid client");
        }

        NguoiDung nguoiDung = nguoiDungRepository.findByMobileNumber(loginRequestDto.getMobileNumber());
        if (nguoiDung == null) {
            throw new BusinessException("Invalid customer");
        }
        if (!BCrypt.checkpw(loginRequestDto.getPassword(), nguoiDung.getPassword())) {
            throw new BusinessException("Invalid customer");
        }

        Calendar calendar = Calendar.getInstance();
        Date issuedAt = calendar.getTime();
        calendar.add(Calendar.MINUTE, 20);
        Date expiredAt = calendar.getTime();

        SecretKey signingKey = Keys.hmacShaKeyFor(Base64.getDecoder().decode(client.getSecret()));
        String accessToken = Jwts.builder()
                .setSubject(client.getUuid())
                .setId(loginRequestDto.getMobileNumber())
                .setIssuedAt(issuedAt)
                .setExpiration(expiredAt)
                .signWith(signingKey)
                .compact();

        CustomerLoginResponseDto responseDto = new CustomerLoginResponseDto();
        responseDto.setToken(accessToken);
        responseDto.setExpiredAt(DateUtils.toString(expiredAt, "dd/MM/yyyy HH:mm:ss"));
        responseDto.setMaNguoiDung(nguoiDung.getMa());
        responseDto.setTenNguoiDung(nguoiDung.getName());
        
        // Add roles and permissions
        var vaiTroList = nguoiDungVaiTroRepository.findByNguoiDungMa(nguoiDung.getMa());
        responseDto.setVaiTros(vaiTroList.stream()
                .map(uvt -> vaiTroMapper.toDto(uvt.getVaiTro()))
                .collect(Collectors.toSet()));
        
        return responseDto;
    }

    @Override
    public CustomerRegisterResponseDto register(NguoidungRegisterRequestDto registerRequestDto) throws BusinessException {
        var clientOptional = clientRepository.findByUuid(registerRequestDto.getClientUuid());
        if (clientOptional.isEmpty()) {
            throw new BusinessException("Invalid client");
        }
        var client = clientOptional.get();
        if (client.getSecret() == null
                || !client.getSecret().equals(registerRequestDto.getSecret())) {
            throw new BusinessException("Invalid client");
        }

        NguoiDung nguoiDung = new NguoiDung();
        nguoiDung.setName(registerRequestDto.getName());
        nguoiDung.setMobileNumber(registerRequestDto.getMobileNumber());
        nguoiDung.setAddress(registerRequestDto.getAddress());
        String hash = BCrypt.hashpw(registerRequestDto.getPassword(), BCrypt.gensalt(12));
        nguoiDung.setPassword(hash);
        nguoiDung = nguoiDungRepository.save(nguoiDung);

        Calendar calendar = Calendar.getInstance();
        Date issuedAt = calendar.getTime();
        calendar.add(Calendar.MINUTE, 20);
        Date expiredAt = calendar.getTime();

        SecretKey signingKey = Keys.hmacShaKeyFor(Base64.getDecoder().decode(client.getSecret()));
        String accessToken = Jwts.builder()
                .setSubject(client.getUuid())
                .setId(registerRequestDto.getMobileNumber())
                .setIssuedAt(issuedAt)
                .setExpiration(expiredAt)
                .signWith(signingKey)
                .compact();

        CustomerRegisterResponseDto responseDto = new CustomerRegisterResponseDto();
        responseDto.setToken(accessToken);
        responseDto.setExpiredAt(DateUtils.toString(expiredAt, "dd/MM/yyyy HH:mm:ss"));

        return responseDto;
    }
}
