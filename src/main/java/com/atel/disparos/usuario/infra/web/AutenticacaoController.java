package com.atel.disparos.usuario.infra.web;

import com.atel.disparos.usuario.domain.Usuario;
import com.atel.disparos.usuario.infra.web.dto.LoginRequest;
import com.atel.disparos.usuario.infra.web.dto.LoginResponse;
import com.atel.disparos.usuario.usecase.UsuarioService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AutenticacaoController {
    private final UsuarioService usuarioService;

    public AutenticacaoController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }


    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest loginRequest) {
        Usuario usuario = usuarioService.autenticar(loginRequest.email(), loginRequest.password());
        return new LoginResponse(usuario.id(), usuario.nome(), usuario.perfil());
    }

}
