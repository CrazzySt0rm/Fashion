package qwe.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class FashionSecurity {

    @Value("${rootXP}")
    private String ort;

    @Value("${rootXL}")
    private String hhru;

    @Value("${rootYP}")
    private String problem;

    @Value("${rootYL}")
    private String jootr;

    @Value("${rootZP}")
    private String adm_p;

    @Value("${rootZL}")
    private String glhf;

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        User.UserBuilder users = User.builder();
        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
        manager.createUser(users.username(ort).password(encoder.encode(hhru)).roles("USER").build());
        manager.createUser(users.username(problem).password(encoder.encode(jootr)).roles("USER").build());
        manager.createUser(users.username(adm_p).password(encoder.encode(glhf)).roles("ADMIN").build());
        return manager;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((requests) -> requests
                        .requestMatchers("/", "/login-page", "/fashion/create",
                                "/fashion/search", "/union-knowledge").permitAll()
                        .requestMatchers("/homeland").hasRole("USER")
                        .requestMatchers("/code-world").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin((form) -> form
                        .loginPage("/login-page")
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/homeland", true)

                        .failureUrl("/login?error=true")
                        .permitAll()
                )
                .logout(form  -> form
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login-page")
                        .permitAll());

        return http.build();
    }


    @Bean
    public PasswordEncoder passwordEncoder() {
        PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
        return encoder;
    }
}
