package com.ms.sp.matriculas.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ms.sp.matriculas.application.port.in.MatriculasPortIn;
import com.ms.sp.matriculas.application.service.MatriculasService;

@Configuration
public class MatriculasConfig {

    @Bean
    public MatriculasPortIn matriculasPortIn(MatriculasService service) {
        return service;
    }
}

