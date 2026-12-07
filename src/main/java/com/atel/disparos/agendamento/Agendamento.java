package com.atel.disparos.agendamento;

import java.time.LocalDateTime;

public record Agendamento(
        Long id,
        Long campanhaId,
        LocalDateTime dataHora,
        boolean ativo,
        LocalDateTime registradoEm
) {

    public Agendamento desativar() {
        return new Agendamento(id, campanhaId, dataHora, false, registradoEm);
    }
}
