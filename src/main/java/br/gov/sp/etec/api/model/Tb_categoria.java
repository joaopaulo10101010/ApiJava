package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity(name="tb_categoria")
public class Tb_categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id_categoria;
    private String Nome_categoria;

    public int getId_categoria() {
        return Id_categoria;
    }
    public void setId_categoria(int Id_categoria) {
        this.Id_categoria = Id_categoria;
    }
    public String getNome_categoria() {
        return Nome_categoria;
    }
    public void setNome_categoria(String Nome_categoria) {
        this.Nome_categoria = Nome_categoria;
    }
}