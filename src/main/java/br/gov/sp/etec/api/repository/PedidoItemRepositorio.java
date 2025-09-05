package br.gov.sp.etec.api.repository;

import br.gov.sp.etec.api.model.Tb_pedido_item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoItemRepositorio extends JpaRepository<Tb_pedido_item, Integer> {
}