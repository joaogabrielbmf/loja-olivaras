package br.unifor.loja.varinha.service;

import br.unifor.loja.varinha.model.Varinha;
import br.unifor.loja.varinha.repository.VarinhaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VarinhaService {

    @Autowired
    private VarinhaRepository repository;

    public List<Varinha> listar() {
        return repository.findAll();
    }

    public Varinha buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Varinha salvar(Varinha varinha) {
        return repository.save(varinha);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public Varinha baixarEstoque(Long id, int quantidade) {
        Varinha varinha = buscar(id);
        if (varinha == null) {
            throw new RuntimeException("Varinha não encontrada");
        }
        if (varinha.getEstoque() < quantidade) {
            throw new RuntimeException("Estoque insuficiente. Disponível: " + varinha.getEstoque());
        }
        varinha.setEstoque(varinha.getEstoque() - quantidade);
        return repository.save(varinha);
    }
}
