package com.tiendaladona.tienda.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import com.tiendaladona.tienda.services.UserService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/TiendaLaDona/**", "/css/**", "/js/**", "/images/**").permitAll()
                .requestMatchers("/AdministracionTiendaLaDona/**").hasRole("ADMINISTRATOR")
                .anyRequest().authenticated()
            )
            .formLogin(login -> login
                .loginPage("/TiendaLaDona/autenticacion/iniciar-sesion")
                .loginProcessingUrl("/TiendaLaDona/autenticacion/iniciar-sesion")
                .usernameParameter("email")
                .passwordParameter("password")
                .successHandler(authenticationSuccessHandler())
                .failureHandler(authenticationFailureHandler())
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/TiendaLaDona/autenticacion/cerrar-sesion")
                .logoutSuccessUrl("/TiendaLaDona/inicio")
                .invalidateHttpSession(true)
                .permitAll()
            );

        return http.build();
    }
    
    @Bean
    @SuppressWarnings("deprecation")
    public AuthenticationProvider authenticationProvider(UserService userService) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationSuccessHandler authenticationSuccessHandler() {
        return (request, response, authentication) -> {
            for (GrantedAuthority authority : authentication.getAuthorities()) {
                String role = authority.getAuthority();
                if ("ROLE_ADMINISTRATOR".equals(role)) {
                    response.sendRedirect("/AdministracionTiendaLaDona/inicio");
                    return;
                } else if ("ROLE_CLIENT".equals(role)) {
                    response.sendRedirect("/TiendaLaDona/inicio");
                    return;
                }
            }
            response.sendRedirect("/TiendaLaDona/autenticacion/iniciar-sesion?error");
        };
    }

    @Bean
    public AuthenticationFailureHandler authenticationFailureHandler() {
        return (request, response, exception) -> {
            request.getSession().setAttribute("error", "Usuario o contraseña incorrectos.");
            response.sendRedirect("/TiendaLaDona/autenticacion/iniciar-sesion?error");
        };
    }
}