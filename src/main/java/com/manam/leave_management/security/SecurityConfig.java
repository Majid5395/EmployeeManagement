//import org.postgresql.util.PasswordUtil;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpEntity;
//import org.springframework.web.servlet.config.annotation.EnableWebMvc;
//
//@Configuration
//@EnableWebMvc
//public class SecurityConfig {
//
//    @Autowired
//    private AuthService authService;
//
//    @Bean
//    public PasswordUtil passwordEncoder() {
//        return new PasswordUtil();
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpEntity http) throws Exception {
//        http
//            .csrf().disable()
//            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
//            .and()
//            .authorizeHttpRequests(auth -> auth
//                .requestMatchers("/auth/login").permitAll()  // Allow login without authentication
//                .requestMatchers(HttpMethod.POST, "/user").hasAuthority("ADMIN")  // Only admin can create users
//                .requestMatchers(HttpMethod.GET, "/user/**").hasAnyAuthority("ADMIN", "HR")  // Admin & HR can fetch users
//                .requestMatchers(HttpMethod.PUT, "/user/**").hasAuthority("ADMIN")  // Only admin can update users
//                .requestMatchers(HttpMethod.DELETE, "/user/**").hasAuthority("ADMIN")  // Only admin can delete users
//                .anyRequest().authenticated()
//            )
//            .addFilterBefore(new AuthFilter(authService), UsernamePasswordAuthenticationFilter.class);
//
//        return http.build();
//    }
//}
