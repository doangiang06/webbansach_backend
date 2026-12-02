package giang.kma.webbansach_backend.security;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import giang.kma.webbansach_backend.filter.jwtFilter;
import giang.kma.webbansach_backend.service.UserService;

@Configuration

public class SecurityConfiguration {
    @Autowired
    private jwtFilter jwtFilter;
@Bean
public BCryptPasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}
 @Bean
public AuthenticationManager authenticationManager(
        AuthenticationConfiguration config)
        throws Exception {

    return config.getAuthenticationManager();
}
    @Bean
    public DaoAuthenticationProvider authenticationProvider(
            UserService userService,
            PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider dap = new DaoAuthenticationProvider(userService);
       
        dap.setPasswordEncoder(passwordEncoder);
        return dap;//dap dùng để kiểm tra một object có quyền gì 
    }
   @Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http.cors(cors -> {
        cors.configurationSource(request -> {
            CorsConfiguration corsConfig = new CorsConfiguration();
            corsConfig.addAllowedOrigin(Endpoints.front_end_host);
            corsConfig.setAllowedMethods(
                Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
            corsConfig.addAllowedHeader("*");
            return corsConfig;
        });
    });

    http.authorizeHttpRequests(configurer ->
        configurer
            .requestMatchers(HttpMethod.GET,    Endpoints.PUBLIC_GET_ENDPOINTS).permitAll()
            .requestMatchers(HttpMethod.POST,   Endpoints.PUBLIC_POST_ENDPOINTS).permitAll()
            .requestMatchers(HttpMethod.GET,    Endpoints.ADMIN_GET_ENDPOINTS).hasAuthority("ADMIN")
            .requestMatchers(HttpMethod.POST,   Endpoints.ADMIN_POST_ENDPOINTS).hasAuthority("ADMIN")
            .requestMatchers(HttpMethod.PUT,    Endpoints.ADMIN_PUT_ENDPOINTS).hasAuthority("ADMIN")
            .requestMatchers(HttpMethod.DELETE, Endpoints.ADMIN_DELETE_ENDPOINTS).hasAuthority("ADMIN")
            .anyRequest().authenticated()
    );

    http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    http.sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
    http.httpBasic(Customizer.withDefaults());
    http.csrf(csrf -> csrf.disable());

    return http.build();
}
}