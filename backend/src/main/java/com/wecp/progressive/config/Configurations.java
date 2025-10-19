package com.wecp.progressive.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class Configurations 
{
    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return (new BCryptPasswordEncoder());
    }

    @Bean
    public WebMvcConfigurer corsConfigurer()
    {
        return new WebMvcConfigurer() {

            @Override
            public void addCorsMappings(CorsRegistry registry) 
            {
                registry.addMapping("/**")
<<<<<<< HEAD
                        .allowedOriginPatterns("*")
                        .allowedMethods("GET", "POST", "DELETE", "PUT","OPTION")
                        //.allowedOrigins("*")
=======
                        .allowedMethods("GET", "POST", "DELETE", "PUT")
                        .allowedOrigins("*")
>>>>>>> 82c214e50561eb199afcbab5acc14f243bf82b74
                        .allowedHeaders("*")
                        .allowCredentials(true);
            }   
        };
    }
}
