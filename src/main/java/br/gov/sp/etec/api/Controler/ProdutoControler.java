package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_produto;
import br.gov.sp.etec.api.repository.ProdutoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ProdutoControler {

    @Autowired
    private ProdutoRepositorio produtoRepositorio;

    @GetMapping("tbprodutos")
    public List<Tb_produto> listaProdutos() {
        return produtoRepositorio.findAll();
    }
}