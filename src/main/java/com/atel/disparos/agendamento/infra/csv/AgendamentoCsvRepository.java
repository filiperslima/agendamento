package com.atel.disparos.agendamento.infra.csv;

import com.atel.disparos.agendamento.Agendamento;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AgendamentoCsvRepository {
    private final Path arquivo = Path.of("saida", "agendamentos.csv");

    public List<Agendamento> listar() {
        List<Agendamento> agendamentos = new ArrayList<>();
        if (!Files.exists(arquivo)) {
            return agendamentos;
        }
        try {
            for (String linha : Files.readAllLines(arquivo)) {
                if (!linha.isBlank()) {
                    String[] p = linha.split(";");
                    agendamentos.add(new Agendamento(
                            Long.valueOf(p[0]),
                            Long.valueOf(p[1]),
                            LocalDateTime.parse(p[2]),
                            Boolean.parseBoolean(p[3]),
                            LocalDateTime.parse(p[4])
                    ));
                }
            }
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
        return agendamentos;
    }

    public Agendamento buscarAtivoPorCampanha(Long campanhaId) {
        for (Agendamento a : listar()) {
            if (a.campanhaId().equals(campanhaId) && a.ativo()) {
                return a;
            }
        }
        return null;
    }
    public void salvar(Agendamento agendamento) {
        List<Agendamento> lista = listar();
        lista.removeIf(a -> a.id().equals(agendamento.id()));
        lista.add(agendamento);
        List<String> linhas = new ArrayList<>();
        for (Agendamento a : lista) {
            linhas.add(a.id() + ";" + a.campanhaId() + ";" + a.dataHora() + ";" + a.ativo() + ";" + a.registradoEm());
        }
        try {
            Files.createDirectories(arquivo.getParent());
            Files.write(arquivo, linhas);
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }
    public Long proximoId() {
        return listar().size() + 1L;
    }

}
