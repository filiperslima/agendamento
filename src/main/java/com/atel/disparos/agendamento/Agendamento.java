package com.atel.disparos.agendamento;

import com.atel.disparos.campanha.Campanha;
import com.atel.disparos.contato.domain.ListaDestinatario;

import java.time.LocalDateTime;

public record Agendamento(
        Long id,
        LocalDateTime dataHora,
        boolean ativo,
        LocalDateTime registradoEm
        ) {
}
