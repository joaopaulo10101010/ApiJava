package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.math.BigDecimal;

@Entity(name="tb_carrinho_item")
public class Tb_carrinho_item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id_carrinho_item;
    private int Id_carrinho;
    private int Id_prod;
    private int quantidade;
    private BigDecimal preco_unitario;

    public int getId_carrinho_item() {
        return Id_carrinho_item;
    }
    public void setId_carrinho_item(int Id_carrinho_item) {
        this.Id_carrinho_item = Id_carrinho_item;
    }
    public int getId_carrinho() {
        return Id_carrinho;
    }
    public void setId_carrinho(int Id_carrinho) {
        this.Id_carrinho = Id_carrinho;
    }
    public int getId_prod() {
        return Id_prod;
    }
    public void setId_prod(int Id_prod) {
        this.Id_prod = Id_prod;
    }
    public int getQuantidade() {
        return quantidade;
    }
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    public BigDecimal getPreco_unitario() {
        return preco_unitario;
    }
    public void setPreco_unitario(BigDecimal preco_unitario) {
        this.preco_unitario = preco_unitario;
    }
}