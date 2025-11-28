package com.ms.sp.reserva.infraestructure.port.in.web;

import com.ms.sp.reserva.application.port.in.ReservaPortIn;
import com.ms.sp.reserva.infraestructure.port.out.record.ReservaRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@Slf4j
@RestController
@RequestMapping("/reservas")
public class ReservasControllerAdapter {

    private final ReservaPortIn reservaPortIn;



    @PostMapping("/create")
    public ResponseEntity<String> criarReserva(@RequestBody ReservaRequest reservaRequest) {
        reservaPortIn.criarReserva(reservaRequest);
        return ResponseEntity.ok("Reserva criada com sucesso!");
    }
}
