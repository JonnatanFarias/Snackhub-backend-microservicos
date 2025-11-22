package br.com.snackhub.pedido_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.snackhub.pedido_service.dto.PagamentoResponse;
import br.com.snackhub.pedido_service.model.Pedido;
import br.com.snackhub.pedido_service.model.StatusPedido;
import br.com.snackhub.pedido_service.service.PedidoService;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
	private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public Pedido criar(@RequestBody Pedido pedido) {
        return pedidoService.criarPedido(pedido);
    }

    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id) {
        return pedidoService.buscarPorId(id);
    }

    @PutMapping("/{id}/status")
    public Pedido atualizarStatus(@PathVariable Long id,
                                  @RequestParam StatusPedido status) {
        return pedidoService.atualizarStatus(id, status);
    }

    @PostMapping("/{id}/pagar")
    public PagamentoResponse pagar(@PathVariable Long id) {
        return pedidoService.pagar(id);
    }
	
}
