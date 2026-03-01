package com.vn.vipassana;

import com.vn.vipassana.common.entity.Client;
import com.vn.vipassana.domain.customer.repository.ClientRepository;
import com.vn.vipassana.domain.customer.dto.request.CustomerLoginRequestDto;
import com.vn.vipassana.domain.customer.dto.request.CustomerRegisterRequestDto;
import com.vn.vipassana.domain.customer.dto.request.NguoidungLoginRequestDto;
import com.vn.vipassana.domain.customer.dto.request.NguoidungRegisterRequestDto;
import com.vn.vipassana.domain.customer.dto.response.CustomerLoginResponseDto;
import com.vn.vipassana.domain.customer.dto.response.CustomerRegisterResponseDto;
import com.vn.vipassana.common.entity.Customer;
import com.vn.vipassana.common.entity.NguoiDung;
import com.vn.vipassana.domain.customer.repository.CustomerRepository;
import com.vn.vipassana.domain.customer.repository.NguoiDungRepository;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class SecurityTest {
    @LocalServerPort
    private int port;
    @Autowired
    private TestRestTemplate restTemplate;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private NguoiDungRepository customerRepository;
    private Client client;
    @BeforeEach
    public void beforeEach() {
        client = new Client();
        SecretKey secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        String secret = Base64.getEncoder().encodeToString(secretKey.getEncoded());
        client.setUuid(UUID.randomUUID().toString());
        client.setSecret(secret);
        client = clientRepository.save(client);
    }
    @AfterEach
    public void afterEach() {
        client = null;
        clientRepository.deleteAll();
        customerRepository.deleteAll();
    }
    private String generateJws(String clientUuid, String secret, String mobilePhone) {
        Calendar calendar = Calendar.getInstance();
        Date issuedAt = calendar.getTime();
        calendar.add(Calendar.MINUTE, 10);
        Date expiredAt = calendar.getTime();

        SecretKey signingKey = Keys.hmacShaKeyFor(Base64.getDecoder().decode(secret));
        return Jwts.builder()
                .setSubject(clientUuid)
                .setId(mobilePhone)
                .setIssuedAt(issuedAt)
                .setExpiration(expiredAt)
                .signWith(signingKey).compact();
    }

    @Test
    public void testLogin() {

        NguoiDung customer = new NguoiDung();
        customer.setName("nguyen tien");
        customer.setMobileNumber("0989633754");
        String hash = BCrypt.hashpw("123", BCrypt.gensalt(12));
        customer.setPassword(hash);
        customer.setAddress("Ha Noi");
        customer = customerRepository.save(customer);

        NguoidungLoginRequestDto dto = new NguoidungLoginRequestDto();
        dto.setClientUuid(client.getUuid());
        dto.setSecret(client.getSecret());
        dto.setMobileNumber(customer.getMobileNumber());
        dto.setPassword("123");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<NguoidungLoginRequestDto> loginReq = new HttpEntity<>(dto, headers);
        ResponseEntity<CustomerLoginResponseDto> response = this.restTemplate
                .exchange("http://localhost:" + port + "/api/public/v1/nguoi-dung/login"
                        , HttpMethod.POST
                        , loginReq
                        , CustomerLoginResponseDto.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    public void testRegister() {

        NguoidungRegisterRequestDto dto = new NguoidungRegisterRequestDto();
        dto.setClientUuid(client.getUuid());
        dto.setSecret(client.getSecret());
        dto.setMobileNumber("0989633754");
        dto.setPassword("123");
        dto.setName("nguyen tien");
        dto.setAddress("ha noi");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<NguoidungRegisterRequestDto> registerReq = new HttpEntity<>(dto, headers);
        ResponseEntity<CustomerRegisterResponseDto> response = this.restTemplate
                .exchange("http://localhost:" + port + "/api/public/v1/customers/register"
                        , HttpMethod.POST
                        , registerReq
                        , CustomerRegisterResponseDto.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }
}
