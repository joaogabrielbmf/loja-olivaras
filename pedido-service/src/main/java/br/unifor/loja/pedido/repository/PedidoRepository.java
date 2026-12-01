package br.unifor.loja.pedido.repository;

import br.unifor.loja.pedido.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

// CAMADA DE ACESSO A DADOS (Camadas)
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
