package com.atel.disparos.envio;

import com.atel.disparos.contato.domain.ListaDestinatario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/campanhas/{campanhaId}/envios")
public class EnvioController {
    private final EnvioService envioService;


    public EnvioController(EnvioService envioService) {
        this.envioService = envioService;
    }


    @PostMapping("/disparar")
    public List<Envio> disparar(@PathVariable Long campanhaId, @RequestBody ListaDestinatario listaDestinatario) {
        return envioService.disparar(campanhaId, listaDestinatario);

    }
}
