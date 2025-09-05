package br.gov.sp.etec.api.repository;

import br.gov.sp.etec.api.model.Tb_categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepositorio extends JpaRepository<Tb_categoria, Integer> {
}