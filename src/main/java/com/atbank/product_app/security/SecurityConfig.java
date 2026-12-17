package com.atbank.product_app.security;

import com.atbank.product_app.utility.Util;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@EnableWebSecurity
@Configuration
public class SecurityConfig extends WebSecurityConfigurerAdapter
{
    @Value("${service.security.secure-key-username}")
    private String username;

    @Value("${service.security.secure-key-password}")
    private String password;

    // authentication
    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception
    {
        try
        {
            PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

            auth.inMemoryAuthentication()
                    .passwordEncoder(passwordEncoder)
                    .withUser(username)
                    .password(passwordEncoder.encode(password))
                    .roles("USER");
        } catch (Exception e)
        {
            Util.showGeneralExceptionInfo(e);
        }
    }

    // authorization
    @Override
    protected void configure(HttpSecurity httpSecurity) throws Exception
    {
        super.configure(httpSecurity);

        httpSecurity.csrf().disable();
    }
}
