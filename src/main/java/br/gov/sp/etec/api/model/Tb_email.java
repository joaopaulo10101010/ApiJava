package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity(name="tb_email")
public class Tb_email {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id_Email;
    private String Cpf_cli;
    private String Email;

    public int getId_Email() {
        return Id_Email;
    }
    public void setId_Email(int Id_Email) {
        this.Id_Email = Id_Email;
    }
    public String getCpf_cli() {
        return Cpf_cli;
    }
    public void setCpf_cli(String Cpf_cli) {
        this.Cpf_cli = Cpf_cli;
    }
    public String getEmail() {
        return Email;
    }
    public void setEmail(String Email) {
        this.Email = Email;
    }
}