package br.unifor.loja.pedido.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// MODEL (MVC) / camada de DOMINIO (Camadas): tabela "pedido"
@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeBruxo;
    private Long varinhaId;
    private String varinhaNome;
    private int quantidade;
    private double valorTotal;   // em galeoes

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeBruxo() { return nomeBruxo; }
    public void setNomeBruxo(String nomeBruxo) { this.nomeBruxo = nomeBruxo; }

    public Long getVarinhaId() { return varinhaId; }
    public void setVarinhaId(Long varinhaId) { this.varinhaId = varinhaId; }

    public String getVarinhaNome() { return varinhaNome; }
    public void setVarinhaNome(String varinhaNome) { this.varinhaNome = varinhaNome; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
}
