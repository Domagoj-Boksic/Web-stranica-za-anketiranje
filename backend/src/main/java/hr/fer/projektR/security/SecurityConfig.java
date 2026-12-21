package hr.fer.projektR.security;

import hr.fer.projektR.korisnik.KorisnikRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   KorisnikRepository korisnikRepository,
                                                   GoogleOidcUserService googleOidcUserService) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .addFilterBefore(new AktivneUlogeFilter(korisnikRepository),
                        AuthorizationFilter.class)
                .authorizeHttpRequests(auth ->
                        auth
                                .requestMatchers("/oauth2/authorization/**",
                                        "/login/oauth2/code/**").permitAll()
                                .requestMatchers("/api/me", "/api/logout").authenticated()
                                .requestMatchers(HttpMethod.POST, "/api/ankete").authenticated()
                                .requestMatchers("/api/ankete", "/api/ankete/**").permitAll()
                                .anyRequest().denyAll()
                )
                .oauth2Login(oauth2 -> oauth2
                        .loginPage("/oauth2/authorization/google") // iskljucuje springov login html
                        .userInfoEndpoint(info -> info
                                .oidcUserService(googleOidcUserService)
                        )
                        .defaultSuccessUrl("http://localhost:5173", true)
                        .failureUrl("http://localhost:5173/login")
                )
                .logout(logout -> logout
                        .logoutUrl("/api/logout")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .logoutSuccessHandler(
                                (request, response, authentication) -> response.setStatus(
                                        HttpStatus.NO_CONTENT.value()))
                )
        ;
        return http.build();
    }
}
