package br.com.fiap.service;

import br.com.fiap.dao.ConsultaDao;
import br.com.fiap.model.ConsultaModel;
import java.util.List;
import java.util.Optional;

public class ConsultaService {
    private ConsultaDao dao = new ConsultaDao();
    private ValidadorConsulta validador = new ValidadorConsulta();

    public List<ConsultaModel> listar() {
        return dao.findAll();
    }

    public ConsultaModel criar(ConsultaModel c) {
        validador.validar(c);
        Optional<ConsultaModel> conflito = dao.findByCpfDataHora(c.getCpf(), c.getData(), c.getHora());
        if (conflito.isPresent()) throw new IllegalStateException("conflito");
        return dao.save(c);
    }

    public ConsultaModel atualizar(Long id, ConsultaModel c) {
        validador.validar(c);
        Optional<ConsultaModel> conflito = dao.findByCpfDataHora(c.getCpf(), c.getData(), c.getHora());
        if (conflito.isPresent() && !conflito.get().getId().equals(id)) throw new IllegalStateException("conflito");
        return dao.update(id, c);
    }

    public void deletar(Long id) {
        dao.delete(id);
    }

    public ConsultaModel buscarPorId(Long id) {
        Optional<ConsultaModel> op = dao.findById(id);
        return op.orElseThrow(() -> new RuntimeException("nao encontrado"));
    }
}
