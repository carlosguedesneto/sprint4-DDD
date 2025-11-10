package br.com.fiap.dao;

import br.com.fiap.model.ConsultaModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class ConexaoBanco {
    private static ConexaoBanco instancia;
    private List<ConsultaModel> dados;
    private AtomicLong seq;

    private ConexaoBanco() {
        dados = new ArrayList<>();
        seq = new AtomicLong(1);
    }

    public static synchronized ConexaoBanco getInstance() {
        if (instancia == null) instancia = new ConexaoBanco();
        return instancia;
    }

    public synchronized ConsultaModel inserir(ConsultaModel c) {
        c.setId(seq.getAndIncrement());
        dados.add(c);
        return c;
    }

    public synchronized List<ConsultaModel> listar() {
        return new ArrayList<>(dados);
    }

    public synchronized Optional<ConsultaModel> buscarPorId(Long id) {
        return dados.stream().filter(d -> d.getId().equals(id)).findFirst();
    }

    public synchronized ConsultaModel atualizar(Long id, ConsultaModel c) {
        Optional<ConsultaModel> op = buscarPorId(id);
        if (!op.isPresent()) throw new RuntimeException("nao encontrado");
        ConsultaModel exist = op.get();
        exist.setNome(c.getNome());
        exist.setCpf(c.getCpf());
        exist.setTelefone(c.getTelefone());
        exist.setData(c.getData());
        exist.setHora(c.getHora());
        exist.setEspecialidade(c.getEspecialidade());
        return exist;
    }

    public synchronized void deletar(Long id) {
        dados.removeIf(d -> d.getId().equals(id));
    }
}
