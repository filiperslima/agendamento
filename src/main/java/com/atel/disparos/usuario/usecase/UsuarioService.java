package com.atel.disparos.usuario.usecase;

import com.atel.disparos.usuario.domain.Usuario;
import com.atel.disparos.usuario.exception.CredenciaisInvalidasException;
import com.atel.disparos.usuario.exception.UsuarioInativoException;
import com.atel.disparos.usuario.exception.UsuarioNotFoundException;
import com.atel.disparos.usuario.infra.UsuarioCsvRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioCsvRepository repositorio;

    public UsuarioService(UsuarioCsvRepository repositorio) {
        this.repositorio = repositorio;
    }

    public Usuario autenticar(String email, String password)  {
        Usuario usuario = repositorio.buscarPorEmail(email);
        if (usuario == null || !usuario.password().equals(password)) {
            throw new CredenciaisInvalidasException();
        }
        if (!usuario.ativo()) {
            throw new UsuarioInativoException();
        }
        return usuario;
    }
}
