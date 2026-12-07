package com.atel.disparos.mensagem.domain;

import com.atel.disparos.contato.domain.Contato;

import java.util.List;

public record ModeloMensagem(
        Long id,
        String nome,
        String texto,
        List<VariavelMensagem> variavel
) {
    public String personalizar(Contato contato) {
        String resultado = texto;
        for (VariavelMensagem variavelMensagem : variavel) {
            String dado = switch (variavelMensagem.campoContato()) {
                case "nome" -> contato.nome();
                default ->
                        throw new IllegalArgumentException("Campo informado inválido: " + variavelMensagem.campoContato());
            };
            resultado = resultado.replace("{{" + variavelMensagem.nome() + "}}", dado);
        }
        if (resultado.contains("{{")) {
            throw new IllegalArgumentException("Existe variavel sem associacao no modelo");
        }
        return resultado;
    }


}
