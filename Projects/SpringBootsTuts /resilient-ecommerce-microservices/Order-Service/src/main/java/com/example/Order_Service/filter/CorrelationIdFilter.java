package com.example.Order_Service.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
//import org.jboss.logging.MDC;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class CorrelationIdFilter extends OncePerRequestFilter {

    private static final String CORRELATION_ID_HEADER="X-Correlation-Id";
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
  String correlation=request.getHeader(CORRELATION_ID_HEADER);
  if (!StringUtils.hasText(correlation)){
   correlation= UUID.randomUUID().toString();
  }
        MDC.put("correlationId",correlation);
       response.setHeader(CORRELATION_ID_HEADER,correlation);
   try{
    filterChain.doFilter(request,response);
   }finally {
       MDC.clear();
   }

    }
}
