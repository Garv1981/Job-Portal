package com.job_portal.api_gateway.filter;

import com.job_portal.api_gateway.service.AuthorizationService;
import com.job_portal.api_gateway.service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class JwtGlobalFilter implements GlobalFilter, Ordered {

    private static final Logger log = LoggerFactory.getLogger(JwtGlobalFilter.class);

    private final JwtService jwtService;
    private final AuthorizationService authorizationService;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();
        log.info("Incoming request: {}", path);

//        String path = exchange.getRequest().getURI().getPath();



        // ✅ Public endpoints
        if (path.startsWith("/api/auth")) {
            return chain.filter(exchange);
        }

        if (path.contains("/v3/api-docs") ||
                path.contains("/swagger-ui") ||
                path.contains("/swagger-ui.html")) {
            return chain.filter(exchange); // allow
        }

        // 🔐 Get Authorization header
        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return buildError(exchange, "Missing or invalid Authorization header", HttpStatus.UNAUTHORIZED);
        }

        String token = authHeader.substring(7);

        try {
            // 🔍 Validate JWT
            Claims claims = jwtService.validateToken(token);

            String email = claims.getSubject();
            String role = (String) claims.get("role");
            Long userId = ((Number) claims.get("userId")).longValue();

            System.out.println("userId: "+userId);

            log.info("User: {}, Role: {}", email, role);

            if (role == null) {
                return buildError(exchange, "Role missing in token", HttpStatus.FORBIDDEN);
            }

            // 🔐 Authorization check
            if (!authorizationService.isAuthorized(path, role)) {
                return buildError(exchange, "Access denied", HttpStatus.FORBIDDEN);
            }

            // ✅ Add headers for downstream services
            ServerWebExchange mutatedExchange = exchange.mutate()
                    .request(r -> r.headers(headers -> {
                        headers.set("X-User-Email", email);
                        headers.set("X-User-Role", role);
                        headers.set("X-User-Id", String.valueOf(userId));
                    }))
                    .build();

            return chain.filter(mutatedExchange);

        } catch (JwtException e) {
            log.error("JWT validation failed: {}", e.getMessage());
            return buildError(exchange, "Invalid or expired token", HttpStatus.UNAUTHORIZED);
        }
    }

    // ✅ Proper JSON error response
    private Mono<Void> buildError(ServerWebExchange exchange, String message, HttpStatus status) {

        exchange.getResponse().setStatusCode(status);
        exchange.getResponse().getHeaders().add("Content-Type", "application/json");

        String body = String.format("""
                {
                  "status": %d,
                  "message": "%s"
                }
                """, status.value(), message);

        var buffer = exchange.getResponse()
                .bufferFactory()
                .wrap(body.getBytes());

        return exchange.getResponse().writeWith(Mono.just(buffer));
    }

    @Override
    public int getOrder() {
        return -1; // High priority
    }
}