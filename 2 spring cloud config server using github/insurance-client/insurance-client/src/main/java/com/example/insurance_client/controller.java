package com.example.insurance_client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
public class controller {
    private RestTemplate restTemplate;

    public controller(RestTemplate r)
    {
        this.restTemplate=r;
    }

    @Value("${insurance.provider.url}")
    String url;

    @GetMapping("/getPlan")
    public List<String> getAllPlans()
    {
        List<String> result=restTemplate.getForObject(url, List.class);
        return result;
    }

}
