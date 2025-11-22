package br.com.snackhub.cliente_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.snackhub.cliente_service.model.Cliente;
import br.com.snackhub.cliente_service.service.ClienteService;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
	
	private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ResponseEntity<Cliente> criar(@RequestBody Cliente cliente) {
        Cliente novo = clienteService.salvar(cliente);
        return ResponseEntity.ok(novo);
    }

    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listarTodos();
    }

    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<Cliente> porCpf(@PathVariable String cpf) {
        Cliente c = clienteService.buscarPorCpf(cpf);
        return c == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(c);
    }

}
