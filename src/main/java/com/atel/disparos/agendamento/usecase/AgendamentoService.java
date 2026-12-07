package com.atel.disparos.agendamento.usecase;

import com.atel.disparos.agendamento.Agendamento;
import com.atel.disparos.agendamento.infra.csv.AgendamentoCsvRepository;
import com.atel.disparos.campanha.Campanha;
import com.atel.disparos.campanha.infra.csv.CampanhaCsvRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AgendamentoService {
    private final AgendamentoCsvRepository agendamentoRepository;
    private final CampanhaCsvRepository campanhaRepository;

    public AgendamentoService(AgendamentoCsvRepository agendamentoRepository, CampanhaCsvRepository campanhaRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.campanhaRepository = campanhaRepository;
    }
    public Agendamento agendar(Long campanhaId, LocalDateTime dataHora) {
        if (dataHora.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("A data precisa ser futura");
        }

        Agendamento novo = new Agendamento(agendamentoRepository.proximoId(), campanhaId, dataHora, true, LocalDateTime.now());
        agendamentoRepository.salvar(novo);

        Campanha campanha = campanhaRepository.buscarPorId(campanhaId);
        campanhaRepository.salvar(campanha.agendar());
        return novo;
    }
    public void cancelar(Long campanhaId) {
        Agendamento agendamento = agendamentoRepository.buscarAtivoPorCampanha(campanhaId);
        agendamentoRepository.salvar(agendamento.desativar());

        Campanha campanha = campanhaRepository.buscarPorId(campanhaId);
        campanhaRepository.salvar(campanha.voltarParaRascunho());
    }
}
