package com.atel.disparos.agendamento.usecase;

import com.atel.disparos.agendamento.Agendamento;
import com.atel.disparos.agendamento.infra.csv.AgendamentoCsvRepository;
import com.atel.disparos.campanha.usecase.CampanhaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class Agendador {
    private final AgendamentoCsvRepository agendamentoRepository;
    private final CampanhaService campanhaService;

    public Agendador(AgendamentoCsvRepository agendamentoRepository, CampanhaService campanhaService) {
        this.agendamentoRepository = agendamentoRepository;
        this.campanhaService = campanhaService;
    }

    @Scheduled(fixedRate = 30000)
    public void verificarDisparos() {
        for (Agendamento agendamento : agendamentoRepository.listar()) {
            if (agendamento.ativo() && agendamento.dataHora().isBefore(LocalDateTime.now())) {

                agendamentoRepository.salvar(agendamento.desativar());
                campanhaService.concluir(agendamento.campanhaId());

                System.out.println("A campanha de id " + agendamento.campanhaId() + " foi disparada com sucesso");
            }
        }
    }
}
