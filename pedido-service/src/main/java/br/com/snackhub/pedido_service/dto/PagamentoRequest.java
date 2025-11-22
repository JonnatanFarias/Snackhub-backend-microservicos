package br.com.snackhub.pedido_service.dto;

import lombok.Data;

@Data
public class PagamentoRequest {
	private Long pedidoId;
    private Double valor;
}
