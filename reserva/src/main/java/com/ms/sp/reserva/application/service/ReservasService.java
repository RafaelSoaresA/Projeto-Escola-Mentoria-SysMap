package com.ms.sp.reserva.application.service;

import com.ms.sp.reserva.application.port.out.KafkaProducerPortOut;
import com.ms.sp.reserva.application.port.in.ReservaPortIn;
import com.ms.sp.reserva.domain.model.MatriculaEvent;
import com.ms.sp.reserva.domain.model.record.CursoResponse;
import com.ms.sp.reserva.domain.model.record.UsuarioResponse;
import com.ms.sp.reserva.infraestructure.port.out.client.CursoClientAdapter;
import com.ms.sp.reserva.infraestructure.port.out.client.MatriculaClientAdapter;
import com.ms.sp.reserva.infraestructure.port.out.client.UsuarioClientAdapter;
import com.ms.sp.reserva.infraestructure.port.out.record.ReservaRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
public class ReservasService implements ReservaPortIn {

    private final KafkaProducerPortOut kafkaProducerPortOut;
    private final UsuarioClientAdapter usuarioClientAdapter;
    private final CursoClientAdapter cursoClientAdapter;
    private final MatriculaClientAdapter matriculaClientAdapter;

    public void criarReserva(ReservaRequest reservaRequest) {
        UsuarioResponse aluno = usuarioClientAdapter.buscarUsuarioPorId(reservaRequest.alunoId().toString());
        UsuarioResponse professor = usuarioClientAdapter.buscarUsuarioPorId(reservaRequest.professorId().toString());
        CursoResponse curso = cursoClientAdapter.buscarCursoPorId(reservaRequest.cursoId().toString());


        if (aluno.tipo().equalsIgnoreCase(professor.tipo())) {
            throw new IllegalArgumentException("Aluno e professor não podem ter o mesmo tipo de usuário.");
        }

        if (matriculaClientAdapter.existeAlunoMatriculado(curso.id(), aluno.id())) {
            throw new IllegalStateException("Aluno já está matriculado neste curso.");
        }

        int totalMatriculas = matriculaClientAdapter.quantidadeAlunosMatriculados(curso.id());

        if (totalMatriculas >= curso.capacidade()) {
            throw new IllegalStateException("Capacidade máxima do curso atingida.");
        }

        MatriculaEvent matriculaEvent = MatriculaEvent.builder()
                .alunoId(aluno.id())
                .alunoNome(aluno.nome())
                .professorId(professor.id())
                .professorNome(professor.nome())
                .cursoId(curso.id())
                .cursoNome(curso.nome())
                .build();

        kafkaProducerPortOut.sendMessage(matriculaEvent);
    }
}
