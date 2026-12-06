package com.atel.disparos.campanha.infra.web;

import com.atel.disparos.campanha.Canal;

public record CampanhaRequest(String nome, String assunto, String conteudo, Canal canal) {
}
