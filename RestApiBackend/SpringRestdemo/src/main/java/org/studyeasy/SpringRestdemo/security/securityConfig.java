package org.studyeasy.SpringRestdemo.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
//import org.springframework.security.config.annotation.web.configurers.oauth2.server.resource.OAuth2ResourceServerConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import org.springframework.security.web.SecurityFilterChain;

import com.nimbusds.jose.JOSEException;
//import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
//import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;

@Configuration
@EnableWebSecurity

public class securityConfig {

   private RSAKey rsaKey;

    @Bean
    public JWKSource<SecurityContext> jwkSource(){
        rsaKey = Jwks.generateRsa();
        JWKSet jwkSet=new JWKSet(rsaKey);
        return (jwkSelector,SecurityContext)->jwkSelector.select(jwkSet);
    }
    // @Bean
    // public InMemoryUserDetailsManager users(){
    //     return new InMemoryUserDetailsManager(
    //         User.withUsername("Lavisha")
    //              .password("{noop}password")
    //              .authorities("read")
    //              .build());
        
   // }

   @Bean
   public static PasswordEncoder passwordEncoder(){
    return new BCryptPasswordEncoder();
   }

    @Bean
    public AuthenticationManager authManager(UserDetailsService userDetailsService){
        var authProvider=new DaoAuthenticationProvider();
        authProvider.setPasswordEncoder(passwordEncoder());
        authProvider.setUserDetailsService(userDetailsService);
        return new ProviderManager(authProvider);
    }
    
    @Bean
    JwtDecoder jwtDecoder() throws JOSEException{
        return NimbusJwtDecoder.withPublicKey(rsaKey.toRSAPublicKey()).build();
    }

    @Bean
    JwtEncoder jwtEncoder(JWKSource<SecurityContext> jwks){
        return new NimbusJwtEncoder(jwks);
       
    }
    @SuppressWarnings("removal")
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http

                .csrf(csrf -> csrf.ignoringRequestMatchers("/db-console/**"))
                .headers(headers -> headers.frameOptions().sameOrigin())
                .authorizeHttpRequests(requests -> {
                    try {
                        requests

                                .requestMatchers("/api/v1/auth/token").permitAll()
                                .requestMatchers("/api/v1/auth/users/add").permitAll()
                                .requestMatchers("/api/v1/auth/users").hasAuthority("SCOPE_ADMIN")
                                .requestMatchers("/api/v1/auth/users/{user_id}/update-authorities").hasAuthority("SCOPE_ADMIN")
                                .requestMatchers("/api/v1/auth/profile").authenticated()
                                .requestMatchers("/api/v1/auth/profile/update-password").authenticated()
                                .requestMatchers("/api/v1/auth/profile/delete").authenticated()
                                // .requestMatchers("/**").permitAll()
                                .requestMatchers("/swagger-ui/**").permitAll()
                                .requestMatchers("/v3/api-docs/**").permitAll()
                                .requestMatchers("/**").permitAll()
                                //.requestMatchers("/db-console/**").permitAll()
                                .and()
                                .oauth2ResourceServer((oauth2) -> oauth2.jwt(Customizer.withDefaults()))
                                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
                    } catch (Exception e) {

                        e.printStackTrace();
                    }
                });
        http.csrf(csrf -> csrf.disable());
        http.headers(headers -> headers.frameOptions().disable());
              
              
               
              return http.build();
    }

   

}
