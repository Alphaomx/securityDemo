package com.social.securitydemo3.controller;

import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;

import java.net.http.HttpResponse;

@Controller
public class PrimeController {

    @GetMapping("/dashboard")
    public ResponseEntity<String> print(){
        return ResponseEntity.ok("Hello World");
    }
    @GetMapping("/normalpage")
    public ResponseEntity<String> printNormal(){
        return ResponseEntity.ok("Hello Normal Page");
    }
    @GetMapping("/getuserdetails")
    public ResponseEntity<String> getDetails(@AuthenticationPrincipal UserDetails userDetails){
        return ResponseEntity.ok(userDetails.getUsername()+" "+userDetails.getPassword()+" "+userDetails.getAuthorities());

    }


}
