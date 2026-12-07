package com.atel.disparos.agendamento.infra.web;

import com.atel.disparos.agendamento.Agendamento;
import com.atel.disparos.agendamento.usecase.AgendamentoService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/campanhas/{campanhaId}/agendamento")
public class AgendamentoController {
    private final AgendamentoService service;

    public AgendamentoController(AgendamentoService service) {
        this.service = service;
    }


    @PostMapping
    public Agendamento agendar(@PathVariable Long campanhaId, @RequestParam LocalDateTime dataHora) {
        return service.agendar(campanhaId, dataHora);
    }
    @DeleteMapping
    public void cancelar(@PathVariable Long campanhaId) {
        service.cancelar(campanhaId);
    }
}
