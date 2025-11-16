package com.web.ratelimiter.config;

import com.web.ratelimiter.exception.CustomException;
import com.web.ratelimiter.service.IPStoreService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class InterceptRequest extends OncePerRequestFilter {

    private final IPStoreService ipStoreService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException{
        String addr= request.getRemoteAddr();//IP
        String uri= request.getRequestURI();//URI

        LocalDateTime requestDatetime = LocalDateTime.now();
        if(!ipStoreService.processRequest(addr,uri,requestDatetime)){
            throw new CustomException("Not allowed", HttpStatus.TOO_MANY_REQUESTS);
        }


        filterChain.doFilter(request, response);
    }
}