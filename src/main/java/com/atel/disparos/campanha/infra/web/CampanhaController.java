package com.atel.disparos.campanha.infra.web;

import com.atel.disparos.campanha.Campanha;
import com.atel.disparos.campanha.Canal;
import com.atel.disparos.campanha.usecase.CampanhaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/campanhas")
public class CampanhaController {
    private final CampanhaService service;

    public CampanhaController(CampanhaService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<Campanha> criar(@RequestBody CampanhaRequest request) {
        Campanha campanha = service.criar(
                request.nome(),
                request.assunto(),
                request.conteudo(),
                request.canal()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(campanha);


    }

    @GetMapping
    public List<Campanha> listar() {

        return service.listar();

    }

    @GetMapping("/{id}")
    public Campanha buscar(@PathVariable Long id) {

        return service.buscar(id);
    }

}
