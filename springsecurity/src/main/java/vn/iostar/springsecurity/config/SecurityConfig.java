package vn.iostar.springsecurity.config;

import org.springframework.http.HttpMethod;
import vn.iostar.springsecurity.service.UserDetailsServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    @Bean
    public DaoAuthenticationProvider daoAuthProvider(UserDetailsServiceImpl uds, BCryptPasswordEncoder enc){
        DaoAuthenticationProvider p = new DaoAuthenticationProvider();
        p.setUserDetailsService(uds);
        p.setPasswordEncoder(enc);
        return p;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/hello", "/css/**", "/js/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/register").permitAll()
                        .requestMatchers("/customer/**").hasAnyRole("USER","ADMIN")   // <-- thêm
                        .requestMatchers("/jsp", "/jsp-login").permitAll()
                        .requestMatchers("/products/**", "/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )

                // tắt CSRF cho API (hoặc disable toàn bộ nếu muốn đơn giản)
                .csrf(csrf -> csrf.ignoringRequestMatchers("/api/**"))
                // .csrf(csrf -> csrf.disable()) // cách đơn giản nhất khi chỉ test
                .formLogin(form -> form.loginPage("/login").permitAll().defaultSuccessUrl("/", true))
                .logout(l -> l
                        .logoutUrl("/logout")                      // URL gọi POST
                        .logoutSuccessUrl("/login?logout")         // về trang login kèm param
                        .invalidateHttpSession(true)               // huỷ session
                        .clearAuthentication(true)                 // xoá auth khỏi SecurityContext
                        .deleteCookies("JSESSIONID")               // xoá cookie phiên
                        .permitAll()
                )

                .exceptionHandling(ex -> ex.accessDeniedPage("/403"));
        return http.build();
    }
}
