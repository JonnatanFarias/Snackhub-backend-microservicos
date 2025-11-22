package br.com.snackhub.cliente_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.snackhub.cliente_service.model.Cliente;

public interface ClienteRepository  extends JpaRepository<Cliente, Long> {
	 Optional<Cliente> findByCpf(String cpf);
}
