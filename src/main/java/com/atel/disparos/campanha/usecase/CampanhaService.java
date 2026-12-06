package com.atel.disparos.campanha.usecase;

import com.atel.disparos.campanha.Campanha;
import com.atel.disparos.campanha.Canal;
import com.atel.disparos.campanha.StatusCampanha;
import com.atel.disparos.campanha.infra.csv.CampanhaCsvRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CampanhaService {

    private final CampanhaCsvRepository repository;
    public CampanhaService(CampanhaCsvRepository repository) {
        this.repository = repository;
    }

    public Campanha criar(String nome, String assunto, String conteudo, Canal canal) {
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome da campanha é obrigatório");
        }
        if(assunto == null || assunto.isBlank()){
            throw new IllegalArgumentException("assunto da campanha é obrigatório");
        }
        if(conteudo == null || conteudo.isBlank()){
            throw new IllegalArgumentException("conteudo da campanha é obrigatório");
        }
        if(canal == null ) {
            throw new IllegalArgumentException("Canal da campanha é obrigatório");
        }
        Campanha campanha = new Campanha(
                repository.proximoId(),
                nome,
                assunto,
                conteudo,
                canal,
                StatusCampanha.RASCUNHO,
                LocalDateTime.now(),
                null);
        repository.salvar(campanha);
        return campanha;
    }

    public List<Campanha> listar() {
        return repository.listarCampanhas();
    }

    public Campanha buscar(Long id) {
        Campanha campanha = repository.buscarPorId(id);
        if (campanha == null) {
            throw new NoSuchElementException("Não foi localizada esta campanha");
        }
        return campanha;
    }
    public void concluir(Long campanhaId){
        Campanha campanha = repository.buscarPorId(campanhaId);
        Campanha novo = campanha.concluir();
        repository.salvar(novo);
    }

}
