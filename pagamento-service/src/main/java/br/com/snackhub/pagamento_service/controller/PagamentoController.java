package br.com.snackhub.pagamento_service.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.snackhub.pagamento_service.dto.PagamentoRequest;
import br.com.snackhub.pagamento_service.dto.PagamentoResponse;
import br.com.snackhub.pagamento_service.service.PagamentoService;

@RestController
@RequestMapping("/pagamentos")
@CrossOrigin("*")
public class PagamentoController {
	 	private final PagamentoService pagamentoService;

	    public PagamentoController(PagamentoService pagamentoService) {
	        this.pagamentoService = pagamentoService;
	    }

	    @PostMapping("/processar")
	    public PagamentoResponse processar(@RequestBody PagamentoRequest request) {

	        boolean aprovado = pagamentoService.processarPagamentoSimulado(
	                request.getTipo(),
	                request.getValor()
	        );

	        return new PagamentoResponse(
	                aprovado,
	                aprovado ? "Pagamento aprovado!" : "Pagamento recusado!"
	        );
	    }
}
