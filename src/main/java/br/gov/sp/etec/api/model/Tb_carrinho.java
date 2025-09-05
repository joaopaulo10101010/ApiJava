package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.time.LocalDateTime;

@Entity(name="tb_carrinho")
public class Tb_carrinho {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id_carrinho;
    private String Cpf_cli;
    private LocalDateTime Data_criacao;

    public int getId_carrinho() {
        return Id_carrinho;
    }
    public void setId_carrinho(int Id_carrinho) {
        this.Id_carrinho = Id_carrinho;
    }
    public String getCpf_cli() {
        return Cpf_cli;
    }
    public void setCpf_cli(String Cpf_cli) {
        this.Cpf_cli = Cpf_cli;
    }
    public LocalDateTime getData_criacao() {
        return Data_criacao;
    }
    public void setData_criacao(LocalDateTime Data_criacao) {
        this.Data_criacao = Data_criacao;
    }
}