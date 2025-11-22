package br.com.snackhub.pagamento_service.service;

import java.util.Random;

import org.springframework.stereotype.Service;

@Service
public class PagamentoService {
	    private final Random random = new Random();

	    public boolean processarPagamentoSimulado(String tipo, Double valor) {
	        // simples simulação: 80% de aprovação
	        return random.nextDouble() < 0.8;
	    }
}
