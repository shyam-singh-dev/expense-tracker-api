package com.tracker.expense_tracker.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;

    public JwtAuthFilter(JwtUtil jwtUtil,
                         CustomUserDetailsService userDetailsService) {
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // Step 1: Authorization header check karo
        String authHeader = request.getHeader("Authorization");

        // Step 2: Header missing ya "Bearer " se start nahi → skip
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Step 3: Token nikalo (Bearer hata ke)
        String token = authHeader.substring(7);

        // Step 4: Token validate karo
        if (jwtUtil.validateToken(token)) {

            // Step 5: Token se email nikalo
            String email = jwtUtil.extractEmail(token);

            // Step 6: User database se lao
            UserDetails userDetails = userDetailsService
                    .loadUserByUsername(email);

            // Step 7: Authentication object banao
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(
                            userDetails, null,
                            userDetails.getAuthorities());

            authToken.setDetails(
                    new WebAuthenticationDetailsSource()
                            .buildDetails(request));

            // Step 8: Spring Security context mein set karo
            SecurityContextHolder.getContext()
                    .setAuthentication(authToken);
        }

        // Step 9: Next filter pe chalo
        filterChain.doFilter(request, response);
    }
}