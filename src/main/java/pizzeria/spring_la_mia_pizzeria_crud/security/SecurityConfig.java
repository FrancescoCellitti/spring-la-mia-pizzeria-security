package pizzeria.spring_la_mia_pizzeria_crud.security;


import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    

    @Bean
	SecurityFilterChain filterChain(HttpSecurity http)
    throws Exception {
      http.authorizeHttpRequests(requests -> requests
        .requestMatchers("/pizza/addPizza", "/pizza/modifica/**").hasAuthority("ADMIN")
        .requestMatchers(HttpMethod.POST, "/pizza/**").hasAuthority("ADMIN")
        .requestMatchers(HttpMethod.GET, "/pizza/*/offerts").hasAuthority("ADMIN")
        .requestMatchers("/").permitAll()
        .requestMatchers("/**").permitAll())
        .formLogin(Customizer.withDefaults());
      return http.build();
    }

    @SuppressWarnings("deprecation")
    @Bean
    DaoAuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();

        authProvider.setUserDetailsService(userDetailService());


        authProvider.setPasswordEncoder(passwordEncoder());



        return authProvider;
    }


    @Bean
    DatabaseUserDetailService userDetailService(){
        return new DatabaseUserDetailService();
    }


    @Bean
    PasswordEncoder passwordEncoder(){
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

}
