package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity(name="tb_telefone")
public class Tb_telefone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id_telefone;
    private String Cpf_cli;
    private String Telefone;
    private String Ddd;

    public int getId_telefone() {
        return Id_telefone;
    }
    public void setId_telefone(int Id_telefone) {
        this.Id_telefone = Id_telefone;
    }
    public String getCpf_cli() {
        return Cpf_cli;
    }
    public void setCpf_cli(String Cpf_cli) {
        this.Cpf_cli = Cpf_cli;
    }
    public String getTelefone() {
        return Telefone;
    }
    public void setTelefone(String Telefone) {
        this.Telefone = Telefone;
    }
    public String getDdd() {
        return Ddd;
    }
    public void setDdd(String Ddd) {
        this.Ddd = Ddd;
    }
}