package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity(name="tb_usuario")
public class Tb_usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id_usuario;
    private String Cpf_cli;
    private String Usuario_cli;
    private String Senha_cli;
    private byte[] Img_path;
    private String Img_caminho;
    private String Cargo_cli;
    private boolean Ativo_cli;

    public int getId_usuario() {
        return Id_usuario;
    }
    public void setId_usuario(int Id_usuario) {
        this.Id_usuario = Id_usuario;
    }
    public String getCpf_cli() {
        return Cpf_cli;
    }
    public void setCpf_cli(String Cpf_cli) {
        this.Cpf_cli = Cpf_cli;
    }
    public String getUsuario_cli() {
        return Usuario_cli;
    }
    public void setUsuario_cli(String Usuario_cli) {
        this.Usuario_cli = Usuario_cli;
    }
    public String getSenha_cli() {
        return Senha_cli;
    }
    public void setSenha_cli(String Senha_cli) {
        this.Senha_cli = Senha_cli;
    }
    public byte[] getImg_path() {
        return Img_path;
    }
    public void setImg_path(byte[] Img_path) {
        this.Img_path = Img_path;
    }
    public String getImg_caminho() {
        return Img_caminho;
    }
    public void setImg_caminho(String Img_caminho) {
        this.Img_caminho = Img_caminho;
    }
    public String getCargo_cli() {
        return Cargo_cli;
    }
    public void setCargo_cli(String Cargo_cli) {
        this.Cargo_cli = Cargo_cli;
    }
    public boolean isAtivo_cli() {
        return Ativo_cli;
    }
    public void setAtivo_cli(boolean Ativo_cli) {
        this.Ativo_cli = Ativo_cli;
    }
}