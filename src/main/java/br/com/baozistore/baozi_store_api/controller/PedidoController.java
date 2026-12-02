package br.com.baozistore.baozi_store_api.controller;

import br.com.baozistore.baozi_store_api.model.Pedido;
import br.com.baozistore.baozi_store_api.repository.PedidoRepository;
import br.com.baozistore.baozi_store_api.repository.ClienteRepository;
import br.com.baozistore.baozi_store_api.repository.ProdutoRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository repository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoController(
            PedidoRepository repository,
            ClienteRepository clienteRepository,
            ProdutoRepository produtoRepository) {

        this.repository = repository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody Pedido pedido) {

        if (pedido.getClienteId() == null ||
                !clienteRepository.existsById(pedido.getClienteId())) {
            return ResponseEntity.badRequest()
                    .body("Cliente nao encontrado.");
        }

        if (pedido.getProdutoId() == null ||
                !produtoRepository.existsById(pedido.getProdutoId())) {
            return ResponseEntity.badRequest()
                    .body("Produto nao encontrado.");
        }

        if (pedido.getQuantidade() == null ||
                pedido.getQuantidade() <= 0) {
            return ResponseEntity.badRequest()
                    .body("Quantidade invalida.");
        }

        pedido.setId(null);
        Pedido novoPedido = repository.save(pedido);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(novoPedido);
    }

    @GetMapping
    public List<Pedido> listarTodos() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}