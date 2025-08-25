package com.poltloc.api_gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity serverHttpSecurity){

        // We are disabling cors and csrf for development purposes
        // cors : allows for cross-origin requests
        // csrf : protects against cross-site request forgery
        serverHttpSecurity.cors(cors -> {}).csrf(ServerHttpSecurity.CsrfSpec::disable)
        // .authorizeExchange : configures security for specific routes
                .authorizeExchange(exchange -> exchange
                        // .anyExchange : matches any request
                        .anyExchange()
                        // .permitAll : allows all requests
                        .permitAll());
        return serverHttpSecurity.build();
    }
}
