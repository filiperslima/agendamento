package com.atel.disparos.contato.infra.web;

import com.atel.disparos.campanha.Canal;
import com.atel.disparos.contato.domain.Contato;
import com.atel.disparos.contato.infra.csv.ContatoCsvExportador;
import com.atel.disparos.contato.infra.csv.ResultadoImportacao;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

@RestController
public class ContatoController {

    @GetMapping("/teste")
    public Map<String, Object> testar() throws Exception {
        List<Contato> contatos = List.of(
                new Contato(1L, "Filipe", "filipe@filipe.com", Canal.EMAIL),
                new Contato(2L, "Filipe", "filipe@filipe.com", Canal.WHATSAPP),
                new Contato(3L, "Filipe", "filipe@filipe.com", Canal.EMAIL)
        );

        ResultadoImportacao resultadoImportacao = new ResultadoImportacao(contatos, null, null, null);

        Path arquivo = Path.of("saida", "contatos.csv");
        new ContatoCsvExportador().exportar(resultadoImportacao.validos(), arquivo);
        return Map.of("resultadoImportacao", resultadoImportacao);
    }
}
