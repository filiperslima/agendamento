package com.atel.disparos.campanha.infra.csv;

import com.atel.disparos.campanha.Campanha;
import com.atel.disparos.campanha.Canal;
import com.atel.disparos.campanha.StatusCampanha;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CampanhaCsvRepository {

    private final Path arquivo = Path.of("registros", "campanhas.csv");

    public List<Campanha> listarCampanhas() {
        List<Campanha> campanhas = new ArrayList<>();
        if (!Files.exists(arquivo)) {
            return campanhas;
        }
        try {
            for (String linha : Files.readAllLines(arquivo)) {
                campanhas.add(converter(linha));
            }
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
        return campanhas;
    }

    public Campanha buscarPorId(Long idCampanha) {
        for (Campanha campanha : listarCampanhas()) {
            if (campanha.id().equals(idCampanha)) {
                return campanha;
            }
        }
        return null;
    }

    public void salvar(Campanha campanha) {
        List<Campanha> lista = listarCampanhas();
        lista.removeIf(c -> c.id().equals(campanha.id()));
        lista.add(campanha);
        escrever(lista);
    }

    public Long proximoId() {
        return listarCampanhas().size() + 1L;
    }

    public Campanha converter(String linha) {
        String[] p = linha.split(";");
        Long id = Long.valueOf(p[0]);
        Canal canal = Canal.valueOf(p[4]);
        StatusCampanha status = StatusCampanha.valueOf(p[5]);
        LocalDateTime criadoEm = LocalDateTime.parse(p[6]);
        return new Campanha(id, p[1], p[2], p[3], canal, status, criadoEm, null);
    }

    public void escrever(List<Campanha> lista) {
        List<String> linhas = new ArrayList<>();
        for (Campanha c : lista) {
            linhas.add(paraLinha(c));
        }
        try {
            Files.createDirectories(arquivo.getParent());
            Files.write(arquivo, linhas);
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }

    private String paraLinha(Campanha campanha) {
        return campanha.id() + ";" + campanha.nome() + ";" + campanha.assunto() + ";" + campanha.conteudo() + ";"
                + campanha.canal() + ";" + campanha.status() + ";" + campanha.criadoEm();
    }
}