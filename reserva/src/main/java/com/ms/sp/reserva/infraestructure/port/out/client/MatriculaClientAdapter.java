package com.ms.sp.reserva.infraestructure.port.out.client;

import com.ms.sp.reserva.application.port.in.MatriculaPortIn;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
        name = "ms-matriculas",
        url = "${app.clients.matriculas-url}",
        path = "/matriculas"
)
public interface MatriculaClientAdapter extends MatriculaPortIn {

    @Override
    @GetMapping("/exists/aluno")
    boolean existeAlunoMatriculado(@RequestParam String alunoId, @RequestParam String cursoId);

    @Override
    @GetMapping("/count-capacity")
    Integer quantidadeAlunosMatriculados(@RequestParam String cursoId);

}
