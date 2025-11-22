package br.com.snackhub.pedido_service.dto;

import lombok.Data;

@Data
public class ProdutoResponse {
	   private Long id;
	    private String nome;
	    private Double preco;
	    private String descricao;
	    private String categoria;
}
