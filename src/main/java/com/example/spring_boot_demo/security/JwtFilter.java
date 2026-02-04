//package com.example.spring_boot_demo.security;
//
//import com.example.spring_boot_demo.services.CustomUserService;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//
//public class JwtFilter extends OncePerRequestFilter {
//    @Autowired
//    private JwtUtill jwtUtill;
//    @Autowired
//    private CustomUserService customUserService;
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        String authHeader=request.getHeader("Authorization");
//        if(authHeader==null|| authHeader.startsWith("Bearer ")){
//            filterChain.doFilter(request,response);
//            return;
//        }
//        String token =authHeader.substring(7);
//        try {
//            String userName = jwtUtill.extractUserName(token);
//            if (userName!=null && SecurityContextHolder.getContext().getAuthentication()==null){
//                UserDetails userDetails=customUserService.loadUserByUsername(userName);
//                if (jwtUtill.validateToken(token,userDetails)){
//                    UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userDetails.getUsername())
//                }
//            }
//
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//    }
//}
