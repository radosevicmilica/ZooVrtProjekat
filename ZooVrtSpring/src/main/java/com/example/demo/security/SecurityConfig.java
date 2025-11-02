package com.example.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	    http
	        .authorizeHttpRequests(requests -> requests
	            .requestMatchers("/", "/index.html", "/korisnik/**", "/prijava/**", "/jsp/**", "/css/**", "/js/**", "/images/**").permitAll()
	            .requestMatchers("/zaposleniKontroler/**").hasRole("ZAPOSLENI")
	            .requestMatchers("/zaposleniDogadjaj/**").hasRole("ZAPOSLENI")
	            .requestMatchers("/posetilacKontroler/**").hasRole("POSETILAC")
	            // ostalo zahteva autentifikaciju
	            .anyRequest().authenticated()
	        )
	        .formLogin(form -> form
	            .loginPage("/prijava/login.jsp")  // login JSP forma
	            .loginProcessingUrl("/login") // URL na koji se šalju podaci iz login forme; 
                // Spring Security automatski obrađuje autentifikaciju (username i password)
	            .defaultSuccessUrl("/korisnik/getPocetnaUlogovan") // gde ide nakon uspesne prijave
//	            .permitAll()
	        )
	        .logout(logout -> logout
	            .logoutSuccessUrl("/odjava/odjava")	         
	            .permitAll()
	        )
	        .exceptionHandling(handling -> handling
	            .accessDeniedPage("/jsp/access_denied.jsp")
	        )
	        .csrf(csrf -> csrf.disable());
	    return http.build();
	}

    @Bean
    public AuthenticationManager authenticationManager(MyDetailUserService userDetailsService,
                                                       PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(provider);
    }

    @Bean
    PasswordEncoder getPasswordEncoder() {
//        return NoOpPasswordEncoder.getInstance(); // za testiranje
    	return new BCryptPasswordEncoder();
    }

}
