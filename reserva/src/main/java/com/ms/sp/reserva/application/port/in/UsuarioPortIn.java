package com.ms.sp.reserva.application.port.in;

import com.ms.sp.reserva.domain.model.record.UsuarioResponse;

public interface UsuarioPortIn {
    UsuarioResponse buscarUsuarioPorId(String id);
}
