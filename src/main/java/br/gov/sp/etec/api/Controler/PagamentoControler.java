package br.gov.sp.etec.api.Controler;

import br.gov.sp.etec.api.model.Tb_pagamento;
import br.gov.sp.etec.api.repository.PagamentoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class PagamentoControler {

    @Autowired
    private PagamentoRepositorio pagamentoRepositorio;

    @GetMapping("tbpagamentos")
    public List<Tb_pagamento> listaPagamentos() {
        return pagamentoRepositorio.findAll();
    }
}