package vn.iotstar.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import vn.iotstar.service.UserInfoService; // <- Chú ý import service của bạn

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // <- Giữ lại annotation này để @PreAuthorize hoạt động
public class SecurityConfig {

    // (1) Lấy ra UserDetailsService mà chúng ta đã định nghĩa (UserInfoService)
    @Bean
    public UserDetailsService userDetailsService() {
        return new UserInfoService();
    }

    // (2) Mã hóa mật khẩu
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // (3) Cấu hình chuỗi bộ lọc bảo mật
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // Cho phép tất cả các request đến /user/new để có thể tạo người dùng mới
                        .requestMatchers("/user/new", "/hello").permitAll() 
                        .requestMatchers("/customer/**").authenticated() // Yêu cầu xác thực cho /customer/**
                )
                .formLogin(Customizer.withDefaults())
                .build();
    }

    // (4) Cấu hình AuthenticationProvider để sử dụng UserDetailsService và PasswordEncoder
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
        authenticationProvider.setUserDetailsService(userDetailsService());
        authenticationProvider.setPasswordEncoder(passwordEncoder());
        return authenticationProvider;
    }
}