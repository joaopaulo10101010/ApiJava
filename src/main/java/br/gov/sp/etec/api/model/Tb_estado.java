package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name="tb_estado")
public class Tb_estado {
    @Id
    private String Uf_est;
    private String Nome_est;

    public String getUf_est() {
        return Uf_est;
    }
    public void setUf_est(String Uf_est) {
        this.Uf_est = Uf_est;
    }
    public String getNome_est() {
        return Nome_est;
    }
    public void setNome_est(String Nome_est) {
        this.Nome_est = Nome_est;
    }
}
