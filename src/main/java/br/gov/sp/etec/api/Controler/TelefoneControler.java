package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_telefone;
import br.gov.sp.etec.api.repository.TelefoneRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class TelefoneControler {

    @Autowired
    private TelefoneRepositorio telefoneRepositorio;

    @GetMapping("tbtelefones")
    public List<Tb_telefone> listaTelefones() {
        return telefoneRepositorio.findAll();
    }
}