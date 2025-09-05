package br.gov.sp.etec.api.repository;

import br.gov.sp.etec.api.model.Tb_telefone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelefoneRepositorio extends JpaRepository<Tb_telefone, Integer> {
}