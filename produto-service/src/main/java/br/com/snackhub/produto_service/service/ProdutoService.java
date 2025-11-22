package br.com.snackhub.produto_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.snackhub.produto_service.model.Categoria;
import br.com.snackhub.produto_service.model.Produto;
import br.com.snackhub.produto_service.repository.ProdutoRepository;

@Service
public class ProdutoService {
	private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto salvar(Produto p) {
        return produtoRepository.save(p);
    }

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public List<Produto> porCategoria(Categoria cat) {
        return produtoRepository.findByCategoria(cat);
    }
}
