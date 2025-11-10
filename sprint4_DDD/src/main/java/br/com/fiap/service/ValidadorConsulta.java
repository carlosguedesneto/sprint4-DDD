package br.com.fiap.service;

import br.com.fiap.model.ConsultaModel;
import java.time.LocalDate;
import java.time.LocalTime;

public class ValidadorConsulta {
    public void validar(ConsultaModel c) {
        if (c.getCpf() == null || !c.getCpf().matches("\\d{11}")) throw new IllegalArgumentException("cpf invalido");
        if (c.getTelefone() == null || !c.getTelefone().matches("\\d{8,11}")) throw new IllegalArgumentException("telefone invalido");
        LocalDate d = c.getData();
        if (d == null) throw new IllegalArgumentException("data invalida");
        int dia = d.getDayOfWeek().getValue();
        if (dia >= 6) throw new IllegalArgumentException("data invalida");
        LocalTime t = c.getHora();
        if (t == null) throw new IllegalArgumentException("hora invalida");
        if (t.isBefore(LocalTime.of(8,0)) || t.isAfter(LocalTime.of(18,0))) throw new IllegalArgumentException("hora invalida");
    }
}
