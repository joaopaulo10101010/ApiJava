package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.math.BigDecimal;

@Entity(name="tb_pedido_item")
public class Tb_pedido_item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id_pedido_item;
    private int Id_pedido;
    private int Id_prod;
    private int quantidade;
    private BigDecimal preco_unitario;
    private BigDecimal desconto_item;

    public int getId_pedido_item() {
        return Id_pedido_item;
    }
    public void setId_pedido_item(int Id_pedido_item) {
        this.Id_pedido_item = Id_pedido_item;
    }
    public int getId_pedido() {
        return Id_pedido;
    }
    public void setId_pedido(int Id_pedido) {
        this.Id_pedido = Id_pedido;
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
    public BigDecimal getDesconto_item() {
        return desconto_item;
    }
    public void setDesconto_item(BigDecimal desconto_item) {
        this.desconto_item = desconto_item;
    }
}