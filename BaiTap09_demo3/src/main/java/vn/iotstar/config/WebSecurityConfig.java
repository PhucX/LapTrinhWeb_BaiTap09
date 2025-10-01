package vn.iotstar.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import vn.iotstar.service.CustomUserDetailsService;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class WebSecurityConfig {

    private final CustomUserDetailsService userDetailsService;

    public WebSecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public static PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests((authorize) -> authorize
                    // Định nghĩa các quy tắc cho từng URL
                    .requestMatchers("/").hasAnyAuthority("USER", "ADMIN", "EDITOR", "CREATOR")
                    .requestMatchers("/new").hasAnyAuthority("ADMIN", "CREATOR")
                    .requestMatchers("/edit/**").hasAnyAuthority("ADMIN", "EDITOR")
                    .requestMatchers("/delete/**").hasAuthority("ADMIN")
                    .requestMatchers("/api/**").permitAll() // API cho đăng ký, đăng nhập thì public
                    .anyRequest().authenticated() // Tất cả các request khác đều cần xác thực
            )
            // Cấu hình form đăng nhập
            .formLogin(login -> login
                    .loginPage("/login") // Đường dẫn tới trang đăng nhập tùy chỉnh
                    .permitAll()
            )
            // Cấu hình đăng xuất
            .logout(logout -> logout
                    .permitAll()
            )
            // Cấu hình trang xử lý khi truy cập bị từ chối
            .exceptionHandling(handling -> handling
                    .accessDeniedPage("/403")
            );

        return http.build();
    }
}