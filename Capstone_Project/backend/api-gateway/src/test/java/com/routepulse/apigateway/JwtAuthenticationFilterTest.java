package com.routepulse.apigateway;

import org.junit.jupiter.api.Test;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JwtAuthenticationFilterTest {

    @Test
    void rejectsUnauthenticatedBookingRequestWith401() {
        JwtAuthenticationFilter filter = new JwtAuthenticationFilter();
        var exchange = MockServerWebExchange.from(MockServerHttpRequest.post("/api/bookings").build());
        filter.filter(exchange, ex -> reactor.core.publisher.Mono.empty()).block();
        assertEquals(HttpStatus.UNAUTHORIZED, exchange.getResponse().getStatusCode());
    }
}
