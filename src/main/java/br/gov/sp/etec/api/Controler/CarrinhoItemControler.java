package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_carrinho_item;
import br.gov.sp.etec.api.repository.CarrinhoItemRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class CarrinhoItemControler {

    @Autowired
    private CarrinhoItemRepositorio carrinhoItemRepositorio;

    @GetMapping("tbcarrinhoitens")
    public List<Tb_carrinho_item> listaCarrinhoItens() {
        return carrinhoItemRepositorio.findAll();
    }
}