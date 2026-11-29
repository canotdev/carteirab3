package br.com.canotdev.carteirab3.marketdata.brapi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class BrapiClientConfig {

    @Bean
    public RestClient brapiRestClient(RestClient.Builder builder,
                                      @Value("${brapi.base-url}") String baseUrl) {
        return builder
                .baseUrl(baseUrl)
                .build();
    }
}
