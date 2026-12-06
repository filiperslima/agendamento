package com.atel.disparos.contato.domain;

import com.atel.disparos.campanha.Canal;

import java.time.LocalDateTime;
import java.util.regex.Pattern;

public record Contato(
        Long id,
        String nome,
        String valor,
        Canal tipo,
        boolean valido,
        boolean optOut,
        LocalDateTime optOutEm
) {


    private static final Pattern EMAIL =
            Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    private static final Pattern TELEFONE = Pattern.compile("^\\d{10,13}$");

    public Contato {
        nome = (nome == null) ? null : nome.trim();
        valor = (valor == null) ? null : valor.trim().toLowerCase();
        valido = validarContato(id, nome, valor, tipo);

    }
    public Contato(Long id, String nome, String valor, Canal tipo) {
        this(id, nome, valor, tipo, false, false, null);
    }

    private static boolean validarContato(Long id, String nome, String valor, Canal tipo) {
        if(id == null || nome == null || valor == null || tipo == null) {
            return false;
        }

        return switch (tipo) {
            case EMAIL -> EMAIL.matcher(valor).matches();
            case SMS, WHATSAPP -> TELEFONE.matcher(valor).matches();
        };

    }

}
