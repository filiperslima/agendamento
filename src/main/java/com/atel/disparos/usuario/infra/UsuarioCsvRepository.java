package com.atel.disparos.usuario.infra;

import com.atel.disparos.usuario.domain.Perfil;
import com.atel.disparos.usuario.domain.Usuario;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioCsvRepository {

    private final Path arquivo = Path.of("saida", "usuarios.csv");

    public List<Usuario> listar() {
        List<Usuario> usuarios = new ArrayList<>();
        if (!Files.exists(arquivo)) {
            return usuarios;
        }
        try {
            for (String linha : Files.readAllLines(arquivo)) {
                if (!linha.isBlank()) {
                    String[] p = linha.split(";");
                    Long id = Long.valueOf(p[0]);
                    Perfil perfil = Perfil.valueOf(p[4]);
                    boolean ativo = Boolean.parseBoolean(p[5]);
                    Usuario usuarioConvertido = new Usuario(id, p[1], p[2], p[3], perfil, ativo);
                    usuarios.add(usuarioConvertido);
                }

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return usuarios;
    }


    public Usuario buscarPorEmail(String email) {
        for (Usuario usuario : listar()) {
            if (usuario.email().equalsIgnoreCase(email)) {
                return usuario;
            }
        }
        return null;
    }
}
