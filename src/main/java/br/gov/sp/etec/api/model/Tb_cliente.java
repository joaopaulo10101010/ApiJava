package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name="tb_cliente")
public class Tb_cliente {
    @Id
    private String Cpf_cli;
    private String Nome_cli;

    public String getCpf_cli() {
        return Cpf_cli;
    }
    public void setCpf_cli(String Cpf_cli) {
        this.Cpf_cli = Cpf_cli;
    }
    public String getNome_cli() {
        return Nome_cli;
    }
    public void setNome_cli(String Nome_cli) {
        this.Nome_cli = Nome_cli;
    }
}