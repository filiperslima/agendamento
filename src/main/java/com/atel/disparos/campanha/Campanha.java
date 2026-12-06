package com.atel.disparos.campanha;

import com.atel.disparos.usuario.Usuario;

import java.time.LocalDateTime;

public record Campanha(
        Long id,
        String nome,
        String assunto,
        String conteudo,
        Canal canal,
        StatusCampanha status,
        LocalDateTime criadoEm,
        Usuario criadoPor
) {
    public Campanha concluir(){
        return new Campanha(id, nome, assunto, conteudo, canal, StatusCampanha.CONCLUIDA, criadoEm, criadoPor);
    }
}
