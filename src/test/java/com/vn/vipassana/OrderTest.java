package com.vn.vipassana;

import com.vn.vipassana.common.entity.*;
import com.vn.vipassana.domain.customer.dto.request.CustomerRegisterRequestDto;
import com.vn.vipassana.domain.customer.dto.request.NguoidungRegisterRequestDto;
import com.vn.vipassana.domain.customer.dto.request.PlaceOrderRequestDto;
import com.vn.vipassana.domain.customer.dto.response.CustomerRegisterResponseDto;
import com.vn.vipassana.domain.customer.dto.response.PlaceOrderResponseDto;
import com.vn.vipassana.domain.customer.repository.*;
import com.google.common.collect.Sets;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import javax.crypto.SecretKey;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class OrderTest {
    @LocalServerPort
    private int port;
    @Autowired
    private TestRestTemplate restTemplate;
    @Autowired
    private NguoiDungRepository customerRepository;
    @Autowired
    private MenuRepository menuRepository;
    @Autowired
    private ClientRepository clientRepository;
    private Set<Long> itemIds = Sets.newHashSet();
    private Long coffeeShopId;
    private Client client;
    private final int sizeOfQueue = 2;
    @BeforeEach
    public void beforeEach() {
        // configuration

        client = new Client();
        SecretKey secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        String secret = Base64.getEncoder().encodeToString(secretKey.getEncoded());
        client.setUuid(UUID.randomUUID().toString());
        client.setSecret(secret);
        client = clientRepository.save(client);
    }
    @AfterEach
    public void afterEach() {
        clientRepository.deleteAll();
        customerRepository.deleteAll();
        menuRepository.deleteAll();

        coffeeShopId = null;
        client = null;
        itemIds.clear();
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
    public void testPlaceOrder() {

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
                .exchange("http://localhost:" + port + "/api/public/v1/nguoi-dung/register"
                        , HttpMethod.POST
                        , registerReq
                        , CustomerRegisterResponseDto.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

        String token = response.getBody().getToken();
        PlaceOrderRequestDto placeOrderRequestDto = new PlaceOrderRequestDto();
        placeOrderRequestDto.setItemIds(itemIds);
        placeOrderRequestDto.setCoffeeShopId(coffeeShopId);

        headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        HttpEntity<PlaceOrderRequestDto> placeOrderReq = new HttpEntity<>(placeOrderRequestDto, headers);
        ResponseEntity<PlaceOrderResponseDto> placeOrderResponse = this.restTemplate
                .exchange("http://localhost:" + port + "/api/public/v1/orders"
                        , HttpMethod.POST
                        , placeOrderReq
                        , PlaceOrderResponseDto.class);
        assertThat(placeOrderResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(placeOrderResponse.getBody().getStatus()).isEqualTo(OrderStatus.PENDING.toString());
    }
}
