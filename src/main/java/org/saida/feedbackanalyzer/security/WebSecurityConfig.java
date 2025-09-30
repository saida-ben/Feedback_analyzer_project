package org.saida.feedbackanalyzer.security;

import org.saida.feedbackanalyzer.business.UserDetailsServiceImpl;
import org.saida.feedbackanalyzer.security.jwt.AuthEntryPointJwt;
import org.saida.feedbackanalyzer.security.jwt.AuthTokenFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableMethodSecurity(// securedEnabled = true, // jsr250Enabled = true,
prePostEnabled = true)
public class WebSecurityConfig {
	@Autowired
	UserDetailsServiceImpl userDetailsService;
	
	@Autowired
	private AuthEntryPointJwt unauthorizedHandler;
	
	@Bean
	public AuthTokenFilter authenticationJwtTokenFilter() {
		return new AuthTokenFilter();
	}
	
	
	@Bean
	 public DaoAuthenticationProvider authenticationProvider() {
		 DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
	
		 authProvider.setUserDetailsService(userDetailsService);
		 authProvider.setPasswordEncoder(passwordEncoder());
	
		 return authProvider; 
	 }
	
	 @Bean
	 public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfiguration) throws Exception {
		 return authConfiguration.getAuthenticationManager();
	 }
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	// Configuration CORS - AJOUT ICI
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		
		// Autoriser votre frontend React
		configuration.setAllowedOrigins(Arrays.asList("http://localhost:3000"));
		
		// Autoriser toutes les méthodes HTTP nécessaires
		configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
		
		// Autoriser tous les headers
		configuration.setAllowedHeaders(Arrays.asList("*"));
		
		// Autoriser les credentials (cookies, authorization headers)
		configuration.setAllowCredentials(true);
		
		// Exposer les headers nécessaires pour le JWT
		configuration.setExposedHeaders(Arrays.asList("Authorization"));
		
		// Appliquer à toutes les routes API
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/api/**", configuration);
		
		return source;
	}
	 
	 @Bean
	 public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	     http.cors(cors -> cors.configurationSource(corsConfigurationSource())) // Configuration CORS mise à jour
	         .csrf().disable()
	         .exceptionHandling().authenticationEntryPoint(unauthorizedHandler).and()
	         .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and()
	         .authorizeRequests()
	         .antMatchers("/api/auth/**").permitAll()
	         .antMatchers("/api/test/**").permitAll()
	         .antMatchers("/api/dashboard/**").permitAll() // Ajout de l'endpoint dashboard
	         .antMatchers("/api/feedbacks/**").hasRole("admin") // restriction admin
	         .anyRequest().authenticated();
	         
	     http.authenticationProvider(authenticationProvider());
	     http.addFilterBefore(authenticationJwtTokenFilter(), UsernamePasswordAuthenticationFilter.class);
	     
	     return http.build();
	 }
}