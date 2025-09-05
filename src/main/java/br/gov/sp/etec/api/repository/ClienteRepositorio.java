package br.gov.sp.etec.api.repository;

import br.gov.sp.etec.api.model.Tb_cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepositorio extends JpaRepository<Tb_cliente, String> {
}