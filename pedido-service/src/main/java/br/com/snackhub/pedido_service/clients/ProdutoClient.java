package br.com.snackhub.pedido_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import br.com.snackhub.pedido_service.dto.ProdutoResponse;

@FeignClient(name = "produto-service", url = "${produto.service.url}")
public interface ProdutoClient {
	
	@GetMapping("/produtos/{id}")
    ProdutoResponse buscarPorId(@PathVariable Long id);
}
