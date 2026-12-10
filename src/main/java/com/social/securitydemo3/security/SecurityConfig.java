package com.social.securitydemo3.security;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Value;
@Configuration
@EnableWebSecurity
public class SecurityConfig {
     @Value("${demo.user.username}")
     private  String userUsername;
     @Value("${demo.user.password}")
     private  String userPassword;
    @Value("${demo.admin.username}")
    private  String adminUsername;
    @Value("${demo.admin.password}")
    private  String adminPassword;

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity)
    {
        httpSecurity.authorizeHttpRequests(
                authorize->authorize
                        .requestMatchers("/dashboard").authenticated()
                        .requestMatchers("/getuserdetails").authenticated()
                        .requestMatchers("/normalpage").permitAll().anyRequest().permitAll()
        ).httpBasic(Customizer.withDefaults());
    return httpSecurity.build();
    }
    @Bean
    PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
    @Bean
    UserDetailsService userDetailsService(PasswordEncoder encoder){
       UserDetails user= User.withUsername(userUsername).
               password(encoder.encode(userPassword))
               .roles("USER").build();
       UserDetails admin=User.withUsername(adminUsername).
               password(encoder.encode(adminPassword))
               .roles("ADMIN").build();
       return new InMemoryUserDetailsManager(user,admin);

    }


}
