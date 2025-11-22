package br.com.snackhub.pagamento_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor @NoArgsConstructor
public class PagamentoResponse {
	private boolean aprovado;
    private String mensagem;
}
