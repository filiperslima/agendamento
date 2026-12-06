package com.atel.disparos.usuario.exception;

public class UsuarioInativoException extends RuntimeException {
    public UsuarioInativoException() {
        super("Usuário inativado");
    }
}
