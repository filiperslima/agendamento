package com.atel.disparos.contato.infra.csv;

import com.atel.disparos.contato.domain.Contato;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public record ResultadoImportacao(List<Contato> contatos, List<Contato> validos, List<Contato> invalidos, List<Contato> duplicados) {

    // todo -> Criar o construtor resumido que nem fizemos no Contato pra não precisar passar os 'null' para os outros atributos
    public ResultadoImportacao{
        contatos = List.copyOf(contatos);

        invalidos = contatos.stream()
                .filter( contato -> !contato.valido())
                .toList();
        Set<String> vistos = new HashSet<>();
        validos = contatos.stream()
                .filter(contato -> contato.valido())
                .filter(contato -> vistos.add(contato.tipo() + "-" + contato.valor()))
                .toList();

        duplicados = buscarDuplicados(contatos);

    }

    private static List<Contato> buscarDuplicados(List<Contato> contatos){
        List<Contato> duplicados = new ArrayList<>();
        Set<String> numerosVistos = new HashSet<>();
        for(Contato c : contatos){
            boolean duplicado = !numerosVistos.add(c.tipo() + "-" + c.valor());
            if(duplicado){
                duplicados.add(c);
            }
        }
        return duplicados;
    }
}
