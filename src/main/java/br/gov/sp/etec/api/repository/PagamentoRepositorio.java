package br.gov.sp.etec.api.repository;

import br.gov.sp.etec.api.model.Tb_pagamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PagamentoRepositorio extends JpaRepository<Tb_pagamento, Integer> {
}