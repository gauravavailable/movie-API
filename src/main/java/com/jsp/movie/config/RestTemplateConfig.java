package com.jsp.movie.config;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.web.client.RestTemplate;

@Controller
public class RestTemplateConfig {

    @Bean
    public RestTemplate getrestTemplate() {
        return new RestTemplate();
    }
}
