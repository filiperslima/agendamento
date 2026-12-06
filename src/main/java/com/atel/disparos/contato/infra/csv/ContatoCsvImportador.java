package com.atel.disparos.contato.infra.csv;

import com.atel.disparos.campanha.Canal;
import com.atel.disparos.contato.domain.Contato;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ContatoCsvImportador implements ContatoImportador {
    public ContatoCsvImportador() {
    }

    @Override
    public ResultadoImportacao importar(Path arquivo) throws IOException {
        List<Contato> contatos = new ArrayList<>();

        try (var leitor = Files.newBufferedReader(arquivo)){
            String linha = leitor.readLine();
            Long id = 0L;
            while((linha = leitor.readLine()) != null) {
                if(linha.isBlank()) continue;
                String[] campos = linha.split(";",-1);
                Long idAtual = id++;
                String nome = campos[0];
                String valor = campos[1];
                String tipo = campos[2].toUpperCase().trim();
                Canal tipoConvertido = Canal.valueOf(tipo);

                Contato novoContato = new Contato(idAtual, nome, valor, tipoConvertido);
                contatos.add(novoContato);

            }
            return new ResultadoImportacao(contatos, null, null, null);
        }
    }
}
