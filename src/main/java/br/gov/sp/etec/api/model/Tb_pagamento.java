package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity(name="tb_pagamento")
public class Tb_pagamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id_pag;
    private String descricao_pag;

    public int getId_pag() {
        return Id_pag;
    }
    public void setId_pag(int Id_pag) {
        this.Id_pag = Id_pag;
    }
    public String getDescricao_pag() {
        return descricao_pag;
    }
    public void setDescricao_pag(String descricao_pag) {
        this.descricao_pag = descricao_pag;
    }
}