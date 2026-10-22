package com.example.rowerytest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class Time{
    @Bean
    public Clock clock() { return Clock.systemUTC(); }
}