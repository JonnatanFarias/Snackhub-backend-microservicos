package br.com.snackhub.produto_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.snackhub.produto_service.model.Categoria;
import br.com.snackhub.produto_service.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{
	List<Produto> findByCategoria(Categoria categoria);
}
