package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_categoria;
import br.gov.sp.etec.api.repository.CategoriaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class CategoriaControler {

    @Autowired
    private CategoriaRepositorio categoriaRepositorio;

    @GetMapping("tbcategorias")
    public List<Tb_categoria> listaCategorias() {
        return categoriaRepositorio.findAll();
    }
}