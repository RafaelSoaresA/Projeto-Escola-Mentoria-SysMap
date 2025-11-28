package com.ms.sp.reserva.infraestructure.port.out.client;

import com.ms.sp.reserva.application.port.in.UsuarioPortIn;
import com.ms.sp.reserva.domain.model.record.UsuarioResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "ms-usuarios",
        url = "${app.clients.usuarios-url}",
        path = "/usuarios/get"
)
public interface UsuarioClientAdapter extends UsuarioPortIn {

    @Override
    @GetMapping("/{id}" )
    UsuarioResponse buscarUsuarioPorId(@PathVariable("id")String id);
}
