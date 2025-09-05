package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity(name="tb_endereco")
public class Tb_endereco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id_endereco;
    private String Cpf_cli;
    private String Cep;
    private String Numero_residencia;
    private String Uf_est;
    private String Endereco;
    private String Complemento;

    public int getId_endereco() {
        return Id_endereco;
    }
    public void setId_endereco(int Id_endereco) {
        this.Id_endereco = Id_endereco;
    }
    public String getCpf_cli() {
        return Cpf_cli;
    }
    public void setCpf_cli(String Cpf_cli) {
        this.Cpf_cli = Cpf_cli;
    }
    public String getCep() {
        return Cep;
    }
    public void setCep(String Cep) {
        this.Cep = Cep;
    }
    public String getNumero_residencia() {
        return Numero_residencia;
    }
    public void setNumero_residencia(String Numero_residencia) {
        this.Numero_residencia = Numero_residencia;
    }
    public String getUf_est() {
        return Uf_est;
    }
    public void setUf_est(String Uf_est) {
        this.Uf_est = Uf_est;
    }
    public String getEndereco() {
        return Endereco;
    }
    public void setEndereco(String Endereco) {
        this.Endereco = Endereco;
    }
    public String getComplemento() {
        return Complemento;
    }
    public void setComplemento(String Complemento) {
        this.Complemento = Complemento;
    }
}