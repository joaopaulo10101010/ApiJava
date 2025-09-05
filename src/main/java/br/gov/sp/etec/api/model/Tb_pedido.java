package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.time.LocalDateTime;

@Entity(name="tb_pedido")
public class Tb_pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id_pedido;
    private String Cpf_cli;
    private int Id_endereco;
    private int Id_pag;
    private String informacao_pag;
    private LocalDateTime Data_pedido;
    private LocalDateTime Data_entrega;
    private String Tipo_entrega;
    private String Status_pedido;

    public int getId_pedido() {
        return Id_pedido;
    }
    public void setId_pedido(int Id_pedido) {
        this.Id_pedido = Id_pedido;
    }
    public String getCpf_cli() {
        return Cpf_cli;
    }
    public void setCpf_cli(String Cpf_cli) {
        this.Cpf_cli = Cpf_cli;
    }
    public int getId_endereco() {
        return Id_endereco;
    }
    public void setId_endereco(int Id_endereco) {
        this.Id_endereco = Id_endereco;
    }
    public int getId_pag() {
        return Id_pag;
    }
    public void setId_pag(int Id_pag) {
        this.Id_pag = Id_pag;
    }
    public String getInformacao_pag() {
        return informacao_pag;
    }
    public void setInformacao_pag(String informacao_pag) {
        this.informacao_pag = informacao_pag;
    }
    public LocalDateTime getData_pedido() {
        return Data_pedido;
    }
    public void setData_pedido(LocalDateTime Data_pedido) {
        this.Data_pedido = Data_pedido;
    }
    public LocalDateTime getData_entrega() {
        return Data_entrega;
    }
    public void setData_entrega(LocalDateTime Data_entrega) {
        this.Data_entrega = Data_entrega;
    }
    public String getTipo_entrega() {
        return Tipo_entrega;
    }
    public void setTipo_entrega(String Tipo_entrega) {
        this.Tipo_entrega = Tipo_entrega;
    }
    public String getStatus_pedido() {
        return Status_pedido;
    }
    public void setStatus_pedido(String Status_pedido) {
        this.Status_pedido = Status_pedido;
    }
}