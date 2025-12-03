package com.magento.demo.service;


import com.magento.demo.config.MagentoConfig;
import com.magento.demo.dto.OrderRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MagentoService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private MagentoConfig config;

    public String createOrder(OrderRequest orderRequest) {
        HttpHeaders headers = new HttpHeaders();
        //headers.set("Authorization", config.getToken());
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<OrderRequest> entity = new HttpEntity<>(orderRequest, headers);
        return restTemplate.postForObject(config.getBaseUrl() + "/orders", entity, String.class);
    }

    public String getOrder(String id) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        //headers.set("Authorization", config.getToken());

        HttpEntity<Void> entity = new HttpEntity<>(headers);
        return restTemplate.exchange(config.getBaseUrl() + "/orders/" + id, HttpMethod.GET, entity, String.class).getBody();
    }
}

