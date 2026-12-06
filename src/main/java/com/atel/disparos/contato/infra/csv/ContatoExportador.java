package com.atel.disparos.contato.infra.csv;

import com.atel.disparos.contato.domain.Contato;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public interface ContatoExportador {
    void exportar(List<Contato> contatos, Path path) throws IOException;
}
