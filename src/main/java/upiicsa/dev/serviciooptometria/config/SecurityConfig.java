package upiicsa.dev.serviciooptometria.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/optometrista/**").hasRole("OPTOMETRISTA")
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults())
                .build();
    }

    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails carlos = User
                .withUsername("carlos.ramirez")
                .password("{noop}Test1234!")
                .roles("OPTOMETRISTA")
                .build();

        UserDetails laura = User
                .withUsername("laura.gonzalez")
                .password("{noop}Test1234!")
                .roles("OPTOMETRISTA")
                .build();

        return new InMemoryUserDetailsManager(carlos, laura);
    }
}