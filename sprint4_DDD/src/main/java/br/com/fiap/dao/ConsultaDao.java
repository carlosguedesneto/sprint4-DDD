package br.com.fiap.dao;

import br.com.fiap.model.ConsultaModel;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public class ConsultaDao {
    private ConexaoBanco banco = ConexaoBanco.getInstance();

    public ConsultaModel save(ConsultaModel c) {
        return banco.inserir(c);
    }

    public List<ConsultaModel> findAll() {
        return banco.listar();
    }

    public Optional<ConsultaModel> findById(Long id) {
        return banco.buscarPorId(id);
    }

    public ConsultaModel update(Long id, ConsultaModel c) {
        return banco.atualizar(id, c);
    }

    public void delete(Long id) {
        banco.deletar(id);
    }

    public Optional<ConsultaModel> findByCpfDataHora(String cpf, LocalDate data, LocalTime hora) {
        return banco.listar().stream()
            .filter(x -> x.getCpf().equals(cpf) && x.getData().equals(data) && x.getHora().equals(hora))
            .findFirst();
    }
}
