package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_estado;
import br.gov.sp.etec.api.repository.EstadoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class EstadoControler {

    @Autowired
    private EstadoRepositorio estadoRepositorio;

    @GetMapping("tbestados")
    public List<Tb_estado> listaEstados() {
        return estadoRepositorio.findAll();
    }
}