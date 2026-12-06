package com.atel.disparos.usuario.exception;

public class CredenciaisInvalidasException extends RuntimeException {
    public CredenciaisInvalidasException() {
        super("Credenciais invalidas");
    }
}
