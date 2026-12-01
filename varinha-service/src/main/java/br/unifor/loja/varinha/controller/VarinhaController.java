package br.unifor.loja.varinha.controller;

import br.unifor.loja.varinha.model.Varinha;
import br.unifor.loja.varinha.service.VarinhaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/varinhas")
@CrossOrigin(origins = "*")
public class VarinhaController {

    @Autowired
    private VarinhaService service;

    @GetMapping
    public List<Varinha> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Varinha> buscar(@PathVariable Long id) {
        Varinha varinha = service.buscar(id);
        if (varinha == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(varinha);
    }

    @PostMapping
    public Varinha criar(@RequestBody Varinha varinha) {
        return service.salvar(varinha);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @PutMapping("/{id}/baixar/{quantidade}")
    public ResponseEntity<?> baixar(@PathVariable Long id, @PathVariable int quantidade) {
        try {
            return ResponseEntity.ok(service.baixarEstoque(id, quantidade));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
