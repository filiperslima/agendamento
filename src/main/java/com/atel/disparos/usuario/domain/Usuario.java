package com.atel.disparos.usuario.domain;

public record Usuario(
        Long id,
        String nome,
        String email,
        String password,
        Perfil perfil,
        boolean ativo
) {
}
