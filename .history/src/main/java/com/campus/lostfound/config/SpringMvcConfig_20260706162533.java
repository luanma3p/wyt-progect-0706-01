package com.campus.lostfound.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;

@Configuration
@ComponentScan(basePackages = {"com.campus.lostfound.controller"})
@EnableWebMvc
public class SpringMvcConfig extends WebMvcConfigurerAdapter {
}