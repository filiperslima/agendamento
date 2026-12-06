package com.atel.disparos.mensagem.domain;

import java.util.List;

public record ModeloMensagem(
        Long id,
        String nome,
        String texto,
        List<VariavelMensagem> variavel
) {


}
