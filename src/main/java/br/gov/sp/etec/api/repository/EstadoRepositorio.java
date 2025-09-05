package br.gov.sp.etec.api.repository;

import br.gov.sp.etec.api.model.Tb_estado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadoRepositorio extends JpaRepository<Tb_estado, String> {
}