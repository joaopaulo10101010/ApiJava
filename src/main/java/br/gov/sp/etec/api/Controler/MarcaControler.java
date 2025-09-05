package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_marca;
import br.gov.sp.etec.api.repository.MarcaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class MarcaControler {

    @Autowired
    private MarcaRepositorio marcaRepositorio;

    @GetMapping("tbmarcas")
    public List<Tb_marca> listaMarcas() {
        return marcaRepositorio.findAll();
    }
}