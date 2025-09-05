package br.gov.sp.etec.api.repository;

import br.gov.sp.etec.api.model.Tb_carrinho_item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarrinhoItemRepositorio extends JpaRepository<Tb_carrinho_item, Integer> {
}