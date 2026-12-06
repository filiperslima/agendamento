package com.atel.disparos.contato.infra.csv;

import com.atel.disparos.contato.domain.Contato;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ContatoCsvExportador implements ContatoExportador {
    @Override
    public void exportar(List<Contato> contatos, Path path) throws IOException {
        try (var escritor = Files.newBufferedWriter(path)) {
            escritor.write("nome;tipo;valor");
            escritor.newLine();
            for (Contato contato : contatos) {
                escritor.write(String.join(";", contato.nome(), contato.tipo().name(), contato.valor()));
            }

        }

    }
}
