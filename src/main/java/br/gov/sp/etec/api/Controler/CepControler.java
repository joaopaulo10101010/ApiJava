package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_cep;
import br.gov.sp.etec.api.repository.CepRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class CepControler {

    @Autowired
    private CepRepositorio cepRepositorio;

    @GetMapping("tbceps")
    public List<Tb_cep> listaCeps() {
        return cepRepositorio.findAll();
    }
}