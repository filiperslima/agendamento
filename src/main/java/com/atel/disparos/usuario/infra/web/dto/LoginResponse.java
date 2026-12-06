package com.atel.disparos.usuario.infra.web.dto;

import com.atel.disparos.usuario.domain.Perfil;

public record LoginResponse(
        Long id,
        String nome,
        Perfil perfil
) {
}
