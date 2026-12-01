package br.unifor.loja.varinha.repository;

import br.unifor.loja.varinha.model.Varinha;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VarinhaRepository extends JpaRepository<Varinha, Long> {
}
