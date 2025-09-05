package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_pedido;
import br.gov.sp.etec.api.repository.PedidoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class PedidoControler {

    @Autowired
    private PedidoRepositorio pedidoRepositorio;

    @GetMapping("tbpedidos")
    public List<Tb_pedido> listaPedidos() {
        return pedidoRepositorio.findAll();
    }
}