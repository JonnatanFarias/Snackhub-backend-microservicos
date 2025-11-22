package br.com.snackhub.pedido_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import br.com.snackhub.pedido_service.dto.PagamentoRequest;
import br.com.snackhub.pedido_service.dto.PagamentoResponse;

@FeignClient(name = "pagamento-service", url = "${pagamento.service.url}")
public interface PagamentoClient {
	    @PostMapping("/pagamentos")
	    PagamentoResponse iniciarPagamento(@RequestBody PagamentoRequest request);

	    @GetMapping("/pagamentos/{pedidoId}")
	    PagamentoResponse buscarPorPedido(@PathVariable Long pedidoId);
}
