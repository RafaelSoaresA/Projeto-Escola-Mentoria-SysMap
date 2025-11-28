package com.ms.sp.reserva.infraestructure.port.out.record;

import java.util.UUID;

public record ReservaRequest(UUID cursoId,
                             UUID alunoId,
                             UUID professorId
){}
