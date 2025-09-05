package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_endereco;
import br.gov.sp.etec.api.repository.EnderecoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class EnderecoControler {

    @Autowired
    private EnderecoRepositorio enderecoRepositorio;

    @GetMapping("tbenderecos")
    public List<Tb_endereco> listaEnderecos() {
        return enderecoRepositorio.findAll();
    }
}