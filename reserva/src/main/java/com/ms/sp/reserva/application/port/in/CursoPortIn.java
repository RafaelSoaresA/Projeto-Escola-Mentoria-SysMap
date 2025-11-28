package com.ms.sp.reserva.application.port.in;

import com.ms.sp.reserva.domain.model.record.CursoResponse;

public interface CursoPortIn {
    CursoResponse buscarCursoPorId(String id);
}
