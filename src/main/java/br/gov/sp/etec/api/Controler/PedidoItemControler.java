package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_pedido_item;
import br.gov.sp.etec.api.repository.PedidoItemRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class PedidoItemControler {

    @Autowired
    private PedidoItemRepositorio pedidoItemRepositorio;

    @GetMapping("tbpedidoitens")
    public List<Tb_pedido_item> listaPedidoItens() {
        return pedidoItemRepositorio.findAll();
    }
}