package com.routepulse.apigateway;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

    @Value("${jwt.secret:RoutePulseSuperSecretKeyForJwtSigningMustBeAtLeast256BitsLong2026!}")
    private String secret;

    private static final List<String> PUBLIC_PATHS = List.of(
            "/api/auth/login",
            "/api/auth/register",
            "/api/auth/validate",
            "/actuator/"
    );

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();
        HttpMethod method = request.getMethod();

        // Allow CORS preflight
        if (method == HttpMethod.OPTIONS) {
            return chain.filter(exchange);
        }

        // Allow public auth & health endpoints
        if (isPublicEndpoint(path, method)) {
            return chain.filter(exchange);
        }

        String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return writeError(exchange.getResponse(), HttpStatus.UNAUTHORIZED, "Missing or invalid Authorization Bearer token");
        }

        String token = authHeader.substring(7);
        Claims claims;
        try {
            SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
            claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
            if (claims.getExpiration().before(new Date())) {
                return writeError(exchange.getResponse(), HttpStatus.UNAUTHORIZED, "JWT token has expired");
            }
        } catch (Exception ex) {
            return writeError(exchange.getResponse(), HttpStatus.UNAUTHORIZED, "Invalid JWT signature or malformed token");
        }

        String email = claims.getSubject();
        String role = String.valueOf(claims.get("role"));

        // Enforce RBAC for Admin / Operator write & audit routes
        if (requiresAdminOrOperator(path, method)) {
            if (!"ADMIN".equalsIgnoreCase(role) && !"OPERATOR".equalsIgnoreCase(role)) {
                return writeError(exchange.getResponse(), HttpStatus.FORBIDDEN,
                        "Access denied: ADMIN or OPERATOR role required for " + method + " " + path);
            }
        }

        // Forward authenticated identity headers downstream
        ServerHttpRequest mutated = request.mutate()
                .header("X-User-Email", email)
                .header("X-User-Role", role)
                .build();
        return chain.filter(exchange.mutate().request(mutated).build());
    }

    private boolean isPublicEndpoint(String path, HttpMethod method) {
        if (path.endsWith("/health")) return true;
        if (PUBLIC_PATHS.stream().anyMatch(path::startsWith)) return true;
        if (method == HttpMethod.GET) {
            return path.startsWith("/api/schedules/search")
                    || path.startsWith("/api/routes")
                    || path.startsWith("/api/buses")
                    || path.startsWith("/api/operators")
                    || path.contains("/booked-seats");
        }
        return false;
    }

    private boolean requiresAdminOrOperator(String path, HttpMethod method) {
        boolean isWrite = method == HttpMethod.POST || method == HttpMethod.PUT
                || method == HttpMethod.PATCH || method == HttpMethod.DELETE;
        if (isWrite && (path.startsWith("/api/operators") || path.startsWith("/api/buses")
                || path.startsWith("/api/routes") || path.startsWith("/api/schedules"))) {
            return true;
        }
        return method == HttpMethod.GET && (path.equals("/api/notifications") || path.equals("/api/bookings"));
    }

    private Mono<Void> writeError(ServerHttpResponse response, HttpStatus status, String message) {
        response.setStatusCode(status);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        String body = String.format("{\"status\":%d,\"error\":\"%s\",\"message\":\"%s\"}",
                status.value(), status.getReasonPhrase(), message);
        DataBuffer buffer = response.bufferFactory().wrap(body.getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }

    @Override
    public int getOrder() {
        return -100;
    }
}
