package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_carrinho;
import br.gov.sp.etec.api.repository.CarrinhoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class CarrinhoControler {

    @Autowired
    private CarrinhoRepositorio carrinhoRepositorio;

    @GetMapping("tbcarrinhos")
    public List<Tb_carrinho> listaCarrinhos() {
        return carrinhoRepositorio.findAll();
    }
}