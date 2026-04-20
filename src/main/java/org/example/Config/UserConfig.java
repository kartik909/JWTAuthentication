package org.example.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

public class UserConfig {
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.withUsername("kartik")
                .password("$2a$10$DowJonesExampleHashReplaceThisWithRealEncodedPassword")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(user);
    }
}
