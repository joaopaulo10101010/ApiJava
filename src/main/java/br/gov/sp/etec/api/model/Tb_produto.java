package br.gov.sp.etec.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.math.BigDecimal;

@Entity(name="tb_produto")
public class Tb_produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id_prod;
    private String Nome_prod;
    private String Descricao_prod;
    private BigDecimal ValorCusto_prod;
    private BigDecimal ValorVenda_prod;
    private BigDecimal Desconto_prod;
    private int Id_categoria;
    private int Id_marca;
    private int QuantidadeEstoque_prod;
    private String img_path;
    private boolean VendaDisponivel_prod;

    public int getId_prod() {
        return Id_prod;
    }
    public void setId_prod(int Id_prod) {
        this.Id_prod = Id_prod;
    }
    public String getNome_prod() {
        return Nome_prod;
    }
    public void setNome_prod(String Nome_prod) {
        this.Nome_prod = Nome_prod;
    }
    public String getDescricao_prod() {
        return Descricao_prod;
    }
    public void setDescricao_prod(String Descricao_prod) {
        this.Descricao_prod = Descricao_prod;
    }
    public BigDecimal getValorCusto_prod() {
        return ValorCusto_prod;
    }
    public void setValorCusto_prod(BigDecimal ValorCusto_prod) {
        this.ValorCusto_prod = ValorCusto_prod;
    }
    public BigDecimal getValorVenda_prod() {
        return ValorVenda_prod;
    }
    public void setValorVenda_prod(BigDecimal ValorVenda_prod) {
        this.ValorVenda_prod = ValorVenda_prod;
    }
    public BigDecimal getDesconto_prod() {
        return Desconto_prod;
    }
    public void setDesconto_prod(BigDecimal Desconto_prod) {
        this.Desconto_prod = Desconto_prod;
    }
    public int getId_categoria() {
        return Id_categoria;
    }
    public void setId_categoria(int Id_categoria) {
        this.Id_categoria = Id_categoria;
    }
    public int getId_marca() {
        return Id_marca;
    }
    public void setId_marca(int Id_marca) {
        this.Id_marca = Id_marca;
    }
    public int getQuantidadeEstoque_prod() {
        return QuantidadeEstoque_prod;
    }
    public void setQuantidadeEstoque_prod(int QuantidadeEstoque_prod) {
        this.QuantidadeEstoque_prod = QuantidadeEstoque_prod;
    }
    public String getImg_path() {
        return img_path;
    }
    public void setImg_path(String img_path) {
        this.img_path = img_path;
    }
    public boolean isVendaDisponivel_prod() {
        return VendaDisponivel_prod;
    }
    public void setVendaDisponivel_prod(boolean VendaDisponivel_prod) {
        this.VendaDisponivel_prod = VendaDisponivel_prod;
    }
}