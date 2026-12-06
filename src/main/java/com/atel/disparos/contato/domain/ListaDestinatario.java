package com.atel.disparos.contato.domain;

import com.atel.disparos.contato.infra.csv.ResultadoImportacao;

import java.util.List;

public record ListaDestinatario(
        Long id,
        String nome,
        String origem,
        List<Contato> contatos) {
    public static ListaDestinatario de(ResultadoImportacao resultado) {
        return new ListaDestinatario(null, null, "CSV", resultado.contatos());
    }
}
