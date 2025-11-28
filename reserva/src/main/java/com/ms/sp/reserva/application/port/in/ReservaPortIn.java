package com.ms.sp.reserva.application.port.in;

import com.ms.sp.reserva.infraestructure.port.out.record.ReservaRequest;

public interface ReservaPortIn {

    void criarReserva(ReservaRequest reservaRequest);
}
