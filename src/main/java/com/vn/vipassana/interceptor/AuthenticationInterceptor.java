package com.vn.vipassana.interceptor;

import com.vn.vipassana.common.entity.Client;
import com.vn.vipassana.domain.customer.repository.ClientRepository;
import com.google.common.io.CharStreams;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.crypto.SecretKey;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Base64;
import java.util.Collections;
import java.util.Optional;

@Slf4j
@Component
public class AuthenticationInterceptor implements HandlerInterceptor {
    @Autowired
    private ClientRepository clientRepository;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (handler instanceof HandlerMethod) {
            String clientUuid = request.getHeader("client-uuid");
            if (StringUtils.isBlank(clientUuid)) {
                log.error("client-uuid is null");
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "missing client uuid");
            }
            Optional<Client> clientOptional = clientRepository.findByUuid(clientUuid);
            if (clientOptional.isEmpty()) {
                log.error("client-uuid is null");
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "missing client uuid");
            }
            Client client = clientOptional.get();
            if (StringUtils.isBlank(client.getSecret())) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "invalid client");
            }
            try {
                String auth = request.getHeader("Authorization");
                String token = auth.split("\\s+")[1];
                if (StringUtils.isBlank(token)) {
                    throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "missing token");
                }
                SecretKey secretKey = Keys.hmacShaKeyFor(Base64.getDecoder().decode(client.getSecret()));
                Jws<Claims> jws = Jwts.parserBuilder()
                        .setSigningKey(secretKey)
                        .build()
                        .parseClaimsJws(token);
                
                // Extract mobile number from token claims
                String mobileNumber = jws.getBody().getId();
                
                // Set authentication in SecurityContext so that @HasPermission can access it
                UsernamePasswordAuthenticationToken authentication = 
                        new UsernamePasswordAuthenticationToken(mobileNumber, null, Collections.emptyList());
                SecurityContextHolder.getContext().setAuthentication(authentication);
                
                return true;
            } catch (ResponseStatusException ex) {
                throw ex;
            } catch (Exception ex) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "invalid token");
            }
        } else {
            return true;
        }
    }


    private String getRequestBody(HttpServletRequest request) {
        try {
            return CharStreams.toString(request.getReader());
        } catch (Exception ex) {
            return null;
        }
    }
}
