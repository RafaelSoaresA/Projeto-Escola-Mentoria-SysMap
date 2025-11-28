package com.ms.sp.reserva.application.port.out;

public interface KafkaProducerPortOut {
    void sendMessage(Object mensagem);
}
