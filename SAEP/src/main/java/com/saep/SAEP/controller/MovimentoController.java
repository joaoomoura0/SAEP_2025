package com.saep.SAEP.controller;

import com.saep.SAEP.model.Movimento;
import com.saep.SAEP.service.MovimentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movimentos")
public class MovimentoController {

    @Autowired
    private MovimentoService movimentoService;

    @GetMapping
    public List<Movimento> listarTodos() {
        return movimentoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movimento> buscarPorId(@PathVariable Integer id) {
        return movimentoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Movimento salvar(@RequestBody Movimento movimento) {
        return movimentoService.salvar(movimento);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Movimento> atualizar(@PathVariable Integer id, @RequestBody Movimento movimento) {
        if (movimentoService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        movimento.setIdtransacao(id);
        return ResponseEntity.ok(movimentoService.salvar(movimento));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        movimentoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
