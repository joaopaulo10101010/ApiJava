package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_usuario;
import br.gov.sp.etec.api.repository.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class UsuarioControler {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @GetMapping("tbusuarios")
    public List<Tb_usuario> listaUsuarios() {
        return usuarioRepositorio.findAll();
    }
}