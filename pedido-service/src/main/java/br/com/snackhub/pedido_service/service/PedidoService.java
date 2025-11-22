package br.com.snackhub.pedido_service.service;

import org.springframework.stereotype.Service;

import br.com.snackhub.pedido_service.clients.PagamentoClient;
import br.com.snackhub.pedido_service.clients.ProdutoClient;
import br.com.snackhub.pedido_service.dto.PagamentoRequest;
import br.com.snackhub.pedido_service.dto.PagamentoResponse;
import br.com.snackhub.pedido_service.dto.ProdutoResponse;
import br.com.snackhub.pedido_service.model.ItemPedido;
import br.com.snackhub.pedido_service.model.Pedido;
import br.com.snackhub.pedido_service.model.StatusPedido;
import br.com.snackhub.pedido_service.repository.PedidoRepository;

@Service
public class PedidoService {
	private final PedidoRepository pedidoRepository;
    private final ProdutoClient produtoClient;
    private final PagamentoClient pagamentoClient;

    public PedidoService(PedidoRepository pedidoRepository,
                         ProdutoClient produtoClient,
                         PagamentoClient pagamentoClient) {
        this.pedidoRepository = pedidoRepository;
        this.produtoClient = produtoClient;
        this.pagamentoClient = pagamentoClient;
    }

    public Pedido criarPedido(Pedido pedido) {

        double total = 0.0;

        for (ItemPedido item : pedido.getItens()) {

            ProdutoResponse produto = produtoClient.buscarPorId(item.getProdutoId());

            item.setPrecoUnitario(produto.getPreco());
            item.setPedido(pedido);

            total += produto.getPreco() * item.getQuantidade();
        }

        pedido.setTotal(total);
        pedido.setStatus(StatusPedido.RECEBIDO);

        return pedidoRepository.save(pedido);
    }

    public Pedido atualizarStatus(Long id, StatusPedido novoStatus) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        pedido.setStatus(novoStatus);
        return pedidoRepository.save(pedido);
    }

    public PagamentoResponse pagar(Long pedidoId) {

        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        PagamentoRequest req = new PagamentoRequest();
        req.setPedidoId(pedido.getId());
        req.setValor(pedido.getTotal());

        return pagamentoClient.iniciarPagamento(req);
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }
}
