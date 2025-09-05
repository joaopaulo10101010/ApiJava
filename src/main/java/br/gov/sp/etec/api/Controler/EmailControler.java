package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_email;
import br.gov.sp.etec.api.repository.EmailRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class EmailControler {

    @Autowired
    private EmailRepositorio emailRepositorio;

    @GetMapping("tbemails")
    public List<Tb_email> listaEmails() {
        return emailRepositorio.findAll();
    }
}