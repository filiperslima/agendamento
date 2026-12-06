package com.atel.disparos.usuario.infra.web.dto;

public record LoginRequest(
        String email,
        String password
) {
}
