package br.com.snackhub.cliente_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.snackhub.cliente_service.model.Cliente;
import br.com.snackhub.cliente_service.repository.ClienteRepository;

@Service
public class ClienteService {
	
	private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente salvar(Cliente c) {
        return clienteRepository.save(c);
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorCpf(String cpf) {
        return clienteRepository.findByCpf(cpf).orElse(null);
    }
}
