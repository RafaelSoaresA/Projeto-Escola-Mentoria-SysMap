package com.ms.sp.reserva.infraestructure.port.out.client;

import com.ms.sp.reserva.application.port.in.CursoPortIn;
import com.ms.sp.reserva.domain.model.record.CursoResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "ms-cursos",
        url = "${app.clients.cursos-url}",
        path = "/cursos/get"
)
public interface CursoClientAdapter extends CursoPortIn {

    @Override
    @GetMapping("/{id}" )
    CursoResponse buscarCursoPorId(@PathVariable("id") String id);
}
