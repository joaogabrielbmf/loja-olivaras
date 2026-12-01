package br.unifor.loja.varinha.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Varinha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String madeira;
    private String nucleo;
    private double preco;   // em galeoes
    private int estoque;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getMadeira() { return madeira; }
    public void setMadeira(String madeira) { this.madeira = madeira; }

    public String getNucleo() { return nucleo; }
    public void setNucleo(String nucleo) { this.nucleo = nucleo; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public int getEstoque() { return estoque; }
    public void setEstoque(int estoque) { this.estoque = estoque; }
}
