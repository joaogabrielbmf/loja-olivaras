package br.unifor.loja.pedido.service;

import br.unifor.loja.pedido.client.VarinhaClient;
import br.unifor.loja.pedido.client.VarinhaDTO;
import br.unifor.loja.pedido.model.Pedido;
import br.unifor.loja.pedido.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// CAMADA DE NEGOCIO (Camadas)
@Service
public class PedidoService {

    @Autowired
    private PedidoRepository repository;

    @Autowired
    private VarinhaClient varinhaClient;

    public List<Pedido> listar() {
        return repository.findAll();
    }

    public Pedido criar(Pedido pedido) {
        if (pedido.getNomeBruxo() == null || pedido.getNomeBruxo().trim().isEmpty()) {
            throw new RuntimeException("Informe o nome do bruxo");
        }
        if (pedido.getQuantidade() <= 0) {
            throw new RuntimeException("Quantidade deve ser maior que zero");
        }

        VarinhaDTO varinha = varinhaClient.buscar(pedido.getVarinhaId());
        if (varinha == null) {
            throw new RuntimeException("Varinha não encontrada");
        }
        if (varinha.getEstoque() < pedido.getQuantidade()) {
            throw new RuntimeException("Estoque insuficiente. Disponível: " + varinha.getEstoque());
        }

        varinhaClient.baixarEstoque(varinha.getId(), pedido.getQuantidade());

        pedido.setVarinhaNome(varinha.getNome());
        pedido.setValorTotal(varinha.getPreco() * pedido.getQuantidade());
        return repository.save(pedido);
    }
}
