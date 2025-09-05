package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_cliente;
import br.gov.sp.etec.api.repository.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ClienteControler {

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    @GetMapping("tbclientes")
    public List<Tb_cliente> listaClientes() {
        return clienteRepositorio.findAll();
    }
}