package org.oxerr.spring.security.phone.samples.helloworld;

import org.oxerr.spring.security.phone.config.annotation.web.configurers.PhoneLoginConfigurer;
import org.oxerr.spring.security.phone.core.userdetails.PhoneUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
public class SecurityConfiguration {

	@Configuration
	public static class FormLoginSecurityConfiguration {

		@Autowired
		private PhoneUserDetailsService phoneUserDetailsService;

		@Bean
		public SecurityFilterChain securityFilterChain(HttpSecurity http)
				throws Exception {
			http
				.authorizeHttpRequests(authorize -> authorize
					.anyRequest().permitAll())
				.formLogin(form -> form
					.loginPage("/login").permitAll())
				.apply(new PhoneLoginConfigurer<>(phoneUserDetailsService))
					.loginProcessingUrl("/login/phone").permitAll();
			return http.build();
		}

	}

}