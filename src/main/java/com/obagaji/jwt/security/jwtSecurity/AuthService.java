package com.obagaji.jwt.security.jwtSecurity;


import com.obagaji.jwt.security.models.User;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class AuthService extends OncePerRequestFilter {

    private final JwtUserDetailsService userDetailsService;
    private  final JwtGeneration jwtGeneration;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
         String authToken  = request.getHeader("Authorization");
         String token ="";
         String username = "";

         if (authToken != null && authToken.startsWith("Bearer "))
         {
             token = authToken.substring(7);
             username = jwtGeneration.extractUsername(token);
         }
         else {
             doFilter(request,response,filterChain);
         }
         if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
             User user = (User) userDetailsService.loadUserByUsername(username);
             if (jwtGeneration.isTokenValid(token, user)) {
                 UsernamePasswordAuthenticationToken authPass = new UsernamePasswordAuthenticationToken(
                         user, null,user.getAuthorities()
                 );
                    authPass.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authPass);

             }
         }
         filterChain.doFilter(request,response);

    }
}
