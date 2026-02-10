package com.common.restDto.staff;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.*;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@AutoConfiguration
@ConditionalOnClass(WebClient.class)
@EnableCaching
public class StaffClientAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(name = "staffWebClient")
    public WebClient staffWebClient(
            WebClient.Builder builder,
            @Value("${services.staff.base-url}") String baseUrl
    ) {
        return builder.baseUrl(baseUrl).build();
    }

    @Bean
    @ConditionalOnMissingBean
    public StaffIdentityClient staffIdentityClient(WebClient staffWebClient) {
        return new StaffIdentityClient(staffWebClient);
    }
}
