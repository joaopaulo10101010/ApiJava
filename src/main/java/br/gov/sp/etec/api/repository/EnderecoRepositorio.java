package br.gov.sp.etec.api.repository;

import br.gov.sp.etec.api.model.Tb_endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepositorio extends JpaRepository<Tb_endereco, Integer> {
}