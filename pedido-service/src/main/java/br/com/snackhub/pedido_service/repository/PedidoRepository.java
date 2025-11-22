package br.com.snackhub.pedido_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.snackhub.pedido_service.model.Pedido;

public interface PedidoRepository  extends JpaRepository<Pedido, Long>{

}
