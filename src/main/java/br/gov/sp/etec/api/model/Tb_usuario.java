package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name="tb_usuario")
public class Tb_usuario {
    @Id
    private Long Id_usuario;
    private String Cpf_cli;
    private String Usuario_cli;
    private String Senha_cli;
    private String Img_path;
    private String Img_caminho;
    private String Cargo_cli;
    private Boolean Ativo_cli;

    public String getUsuario_cli() {
        return Usuario_cli;
    }

    public void setUsuario_cli(String usuario_cli) {
        Usuario_cli = usuario_cli;
    }

    public String getSenha_cli() {
        return Senha_cli;
    }

    public void setSenha_cli(String senha_cli) {
        Senha_cli = senha_cli;
    }

    public String getImg_path() {
        return Img_path;
    }

    public void setImg_path(String img_path) {
        Img_path = img_path;
    }

    public String getImg_caminho() {
        return Img_caminho;
    }

    public void setImg_caminho(String img_caminho) {
        Img_caminho = img_caminho;
    }

    public String getCargo_cli() {
        return Cargo_cli;
    }

    public void setCargo_cli(String cargo_cli) {
        Cargo_cli = cargo_cli;
    }

    public Boolean getAtivo_cli() {
        return Ativo_cli;
    }

    public void setAtivo_cli(Boolean ativo_cli) {
        Ativo_cli = ativo_cli;
    }

    public Long getId_usuario() {
        return Id_usuario;
    }

    public void setId_usuario(Long id_usuario) {
        Id_usuario = id_usuario;
    }

    public String getCpf_cli() {
        return Cpf_cli;
    }

    public void setCpf_cli(String cpf_cli) {
        Cpf_cli = cpf_cli;
    }




}
