package com.atel.disparos.envio;

import com.atel.disparos.contato.domain.Contato;

import java.time.LocalDateTime;

public record Envio(
        Long id,
        StatusEnvio status,
        LocalDateTime enviadoEm,
        String mensagemErro,
        int tentativas,
        Contato contato,
        Long campanhaId

) {
}
