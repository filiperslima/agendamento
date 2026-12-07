package com.atel.disparos.campanha;


import com.atel.disparos.usuario.domain.Usuario;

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
    public Campanha agendar() {
        return new Campanha(id, nome, assunto, conteudo, canal, StatusCampanha.AGENDADA, criadoEm, criadoPor);
    }
    public Campanha voltarParaRascunho() {
        return new Campanha(id, nome, assunto, conteudo, canal, StatusCampanha.RASCUNHO, criadoEm, criadoPor);
    }
    public Campanha iniciarExecucao() {
        return new Campanha(id, nome, assunto, conteudo, canal, StatusCampanha.EM_EXECUCAO, criadoEm, criadoPor);
    }
}
