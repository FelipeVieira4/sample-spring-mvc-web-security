package com.course.demoSecurity.security;

import java.util.Arrays;

import javax.sql.DataSource;

import org.springframework.security.config.Customizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.course.demoSecurity.Entity.User;
import com.course.demoSecurity.repository.UserRepository;

@Configuration
public class DemoSecurityConfig {

    // @Bean
    // public InMemoryUserDetailsManager userDetailsManager() {

    //     UserDetails john = User.builder()
    //             .username("john")
    //             .password("{noop}abcd")
    //             .roles("EMPLOYEE")
    //             .build();

    //     UserDetails mary = User.builder()
    //             .username("mary")
    //             .password("{noop}test123")
    //             .roles("EMPLOYEE", "MANAGER")
    //             .build();

    //     UserDetails susan = User.builder()
    //             .username("susan")
    //             .password("{noop}test123")
    //             .roles("EMPLOYEE", "MANAGER", "ADMIN")
    //             .build();

    //     return new InMemoryUserDetailsManager(john, mary, susan);
    // }

    // @Bean
    // public UserDetailsManager userDetailsManager(DataSource dataSource){
    //     return new JdbcUserDetailsManager(dataSource);
    // }

    @Bean
    public UserDetailsService userDetailsService(UserRepository repository) {

        return username -> {

            User user = repository.findByUserName(username)
                .orElseThrow(() ->
                    new UsernameNotFoundException("Usuário não encontrado")
                );

            //String[] roles = user.getRoles().toArray(new String[0]);
            String[] roles = user.getRoles().stream().map(String::toUpperCase).toArray(String[]::new);

            System.out.println("Usuário: " + user.getUserName());
            System.out.println("Roles no banco: " + user.getRoles());
            System.out.println("Roles convertidos: " + Arrays.toString(roles));

            // return org.springframework.security.core.userdetails.User
            //     .withUsername(user.getUserName())
            //     .password(user.getPassword())
            //     .disabled(!Boolean.TRUE.equals(user.getEnabled()))
            //     .roles(roles)
            //     .build();

            var userDetails = org.springframework.security.core.userdetails.User
                .withUsername(user.getUserName())
                .password(user.getPassword())
                .disabled(!Boolean.TRUE.equals(user.getEnabled()))
                .roles(roles)
                .build();

            System.out.println("Authorities: " + userDetails.getAuthorities());

            return userDetails;
        };
    }

    @Bean
    public PasswordEncoder passwordEncoder(@Value("${app.jwt.key-word}") String keyWord){
        BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder(12);
        return new PasswordEncoder() {
            @Override
            public String encode(CharSequence rawPassword) {
                return bcrypt.encode(rawPassword + keyWord);
            }

            @Override
            public boolean matches(
                    CharSequence rawPassword,
                    String encodedPassword) {

                return bcrypt.matches(
                    rawPassword + keyWord,
                    encodedPassword
                );
            }
        };
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.authorizeHttpRequests(configure ->
                configure
                    .requestMatchers("/").hasRole("EMPLOYEE")
                    .requestMatchers("/leaders/**").hasRole("MANAGER")
                    .requestMatchers("/systems/**").hasRole("ADMIN")
                    .anyRequest().authenticated()
        ).formLogin(form ->
            form
                .loginPage("/showMyLoginPage")
                .loginProcessingUrl("/authenticateTheUser")
                .permitAll()
        ).logout(logout ->
            logout.permitAll()
        ).exceptionHandling(configurer ->
            configurer.accessDeniedPage("/acess-danied")
        );
        // .csrf(
        //     csfr -> csfr.disable()
        // ).httpBasic(
        //     Customizer.withDefaults()
        // );

        return httpSecurity.build();
    }    
}
