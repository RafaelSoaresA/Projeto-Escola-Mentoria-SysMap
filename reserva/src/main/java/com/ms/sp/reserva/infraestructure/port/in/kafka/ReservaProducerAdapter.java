package com.ms.sp.reserva.infraestructure.port.in.kafka;

import com.ms.sp.reserva.application.port.out.KafkaProducerPortOut;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class ReservaProducerAdapter implements KafkaProducerPortOut {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${app.kafka.topic-reserva}")
    private String topicReserva;

    public ReservaProducerAdapter(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void sendMessage(Object mensagem) {
        kafkaTemplate.send(topicReserva, mensagem);
    }
}
