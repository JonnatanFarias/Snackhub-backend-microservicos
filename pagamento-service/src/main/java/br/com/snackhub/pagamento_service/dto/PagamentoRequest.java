package br.com.snackhub.pagamento_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor @NoArgsConstructor
public class PagamentoRequest {
	 	private String tipo; // ex: PIX, CARTAO, DINHEIRO
	    private Double valor;
}
