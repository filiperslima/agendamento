package com.atel.disparos.contato.infra.csv;

import java.io.IOException;
import java.nio.file.Path;

public interface ContatoImportador {
    // Deixar como path no momento, futuramente eu boto pra receber o byte[] mesmo
    ResultadoImportacao importar(Path arquivo) throws IOException;

}
