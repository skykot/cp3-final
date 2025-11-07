package com.fiap.cp3final.web;

import com.fiap.cp3final.domain.Pedido;
import com.fiap.cp3final.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pedido> listar() {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<Pedido> criar(@RequestBody Pedido pedido) {
        return ResponseEntity.ok(service.salvar(pedido));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedido> atualizar(@PathVariable("id") Long id, @RequestBody Pedido body) {
        return service.buscarPorId(id)
                .map(p -> {
                    p.setCliente(body.getCliente());
                    p.setDescricao(body.getDescricao());
                    p.setValor(body.getValor());
                    return ResponseEntity.ok(service.salvar(p));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) {
        return service.buscarPorId(id)
                .map(p -> {
                    service.deletar(id);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
