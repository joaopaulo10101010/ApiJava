package br.gov.sp.etec.api.repository;

import br.gov.sp.etec.api.model.Tb_carrinho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarrinhoRepositorio extends JpaRepository<Tb_carrinho, Integer> {
}