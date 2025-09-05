package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity(name="tb_marca")
public class Tb_marca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id_marca;
    private String Nome_marca;

    public int getId_marca() {
        return Id_marca;
    }
    public void setId_marca(int Id_marca) {
        this.Id_marca = Id_marca;
    }
    public String getNome_marca() {
        return Nome_marca;
    }
    public void setNome_marca(String Nome_marca) {
        this.Nome_marca = Nome_marca;
    }
}