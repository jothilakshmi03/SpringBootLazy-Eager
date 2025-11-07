package com.lazyAndEager.config;

import com.lazyAndEager.controller.EagerLoader;
import com.lazyAndEager.controller.LazyLoader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration
public class Config {

    @Bean
    public LazyLoader lazyLoader(){
        return new LazyLoader();
    }
    @Bean
    @Lazy
    public EagerLoader eagerLoader(){
        return new EagerLoader();
    }

}
