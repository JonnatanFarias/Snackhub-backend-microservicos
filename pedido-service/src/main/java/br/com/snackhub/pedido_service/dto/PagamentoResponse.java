package br.com.snackhub.pedido_service.dto;

import lombok.Data;

@Data
public class PagamentoResponse {
	private Long id;
    private Long pedidoId;
    private Double valor;
    private String status;
}
