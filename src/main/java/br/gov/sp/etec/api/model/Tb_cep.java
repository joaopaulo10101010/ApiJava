package br.gov.sp.etec.api.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name="tb_cep")
public class Tb_cep {
    @Id
    private String Cep;
    private String Bairro;
    private String Cidade;

    public String getCep() {
        return Cep;
    }

    public void setCep(String cep) {
        Cep = cep;
    }

    public String getBairro() {
        return Bairro;
    }

    public void setBairro(String bairro) {
        Bairro = bairro;
    }

    public String getCidade() {
        return Cidade;
    }

    public void setCidade(String cidade) {
        Cidade = cidade;
    }
}
