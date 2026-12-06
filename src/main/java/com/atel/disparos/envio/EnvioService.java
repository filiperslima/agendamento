package com.atel.disparos.envio;

import com.atel.disparos.campanha.usecase.CampanhaService;
import com.atel.disparos.contato.domain.Contato;
import com.atel.disparos.contato.domain.ListaDestinatario;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class EnvioService {

    private final CampanhaService campanhaService;
    private final List<Envio> envios = new ArrayList<>();

    public EnvioService(CampanhaService campanhaService) {
        this.campanhaService = campanhaService;
    }

    public List<Envio> disparar(Long campanhaId, ListaDestinatario listaDestinatario) {
        List<Envio> novos = new ArrayList<>();
        long id = listaDestinatario.contatos().size() + 1;
        for (Contato contato : listaDestinatario.contatos()) {
            Envio envio;
            if (contato.valido()){
                envio = new Envio(id, StatusEnvio.ENVIADO,  LocalDateTime.now(), null,1,contato, campanhaId);

            } else {
                envio =  new Envio(id, StatusEnvio.FALHA,  LocalDateTime.now(), null,1,contato, campanhaId);
            }
            envios.add(envio);
            novos.add(envio);
        }
        campanhaService.concluir(campanhaId);
        return novos;
    }
}
