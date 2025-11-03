package com.rosanegra.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.jwt.JwtDecoders;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private static final String[] USER_RESOURCES = {"/loans/**", "/balance/**"};
    private static final String[] ADMIN_RESOURCES = {"/accounts/**", "/cards/**"};
    private static final String ROLE_ADMIN = "ADMIN";
    private static final String ROLE_USER = "USER";



    // para clientes que consumen APIs con JWT
    @Bean
    SecurityFilterChain clientSecurityFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/**") // Aplica a endpoints de API
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(ADMIN_RESOURCES).hasRole(ROLE_ADMIN)
                        .requestMatchers(USER_RESOURCES).hasRole(ROLE_USER)
                        //    .requestMatchers(ADMIN_RESOURCES).hasAuthority(AUTH_WRITE)
                        //    .requestMatchers(USER_RESOURCES).hasAuthority(AUTH_READ)
                        .anyRequest().permitAll()
                )
                .oauth2ResourceServer(oauth -> oauth.jwt(
                        configJwt -> configJwt.decoder(JwtDecoders.fromIssuerLocation("http://localhost:9000"))
                ));
      /*cuando tenemos la configuracion en un solo proyect es default
        .oauth2ResourceServer(oauth ->
                oauth.jwt(Customizer.withDefaults()))*/
        return
                http.build();
    }

    @Bean
    JwtGrantedAuthoritiesConverter jwtGrantedAuthoritiesConverter(){
        var converter = new JwtGrantedAuthoritiesConverter();
        converter.setAuthorityPrefix("");
        return converter;
    }

    @Bean
    JwtAuthenticationConverter jwtAuthenticationConverter(){
        var authoritiesConverter = new JwtGrantedAuthoritiesConverter();
        authoritiesConverter.setAuthoritiesClaimName("roles");
        authoritiesConverter.setAuthorityPrefix("");
        var converterResponse = new JwtAuthenticationConverter();
        converterResponse.setJwtGrantedAuthoritiesConverter(authoritiesConverter);
        //   converterResponse.setJwtGrantedAuthoritiesConverter(settings);
        return converterResponse;
    }

}

    /*
     * Registra un cliente OAuth2 en memoria para pruebas.
     * Se utiliza para que aplicaciones externas (como Postman o un frontend)
     * puedan autenticarse contra el Authorization Server usando clientId y clientSecret.
    @Bean
    RegisteredClientRepository clientRepository() {
        var client = RegisteredClient
                .withId(UUID.randomUUID().toString())
                .clientId("rosa-negra")
                .clientSecret("{noop}secret") // para pruebas; en producción debe ir hasheado
                .scope("read")
                .redirectUri("http://localhost:8080/login/oauth2/code/rosa-negra")
                .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                .build();

        return new InMemoryRegisteredClientRepository(client);
    }
    */