package com.ms.sp.matriculas.infrastructure.port.in.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ms.sp.matriculas.application.port.in.MatriculasPortIn;
import com.ms.sp.matriculas.domain.model.Matricula;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class MatriculasConsumerAdapter {

    private final MatriculasPortIn matriculasService;
    private final ObjectMapper objectMapper;
    public MatriculasConsumerAdapter(MatriculasPortIn matriculasService, ObjectMapper objectMapper) {
        this.matriculasService = matriculasService;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "reserva", groupId = "matriculas-consumer-group")
    public void consume(String message) {
        try {
            var matricula = objectMapper.readValue(message, Matricula.class);
            matriculasService.saveMatricula(matricula);
            System.out.println("Matricula registrada a partir da mensagem Kafka: " + matricula);
        } catch (Exception e) {
            System.err.println("Erro ao processar mensagem Kafka: " + e.getMessage());
        }
    }
}
