package unify.modules.estoque.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import unify.modules.estoque.dto.MaterialDtos.*;
import unify.modules.estoque.service.MaterialService;

import java.util.List;

@RestController
@RequestMapping("/materiais")
@RequiredArgsConstructor
public class MaterialController {
    private final MaterialService materialService;

    @PostMapping
    public ResponseEntity<MaterialResponse> criar(@Valid @RequestBody CriarMaterialRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(materialService.criar(request));
    }

    @GetMapping
    public ResponseEntity<List<MaterialResponse>> listarTodos() {
        return ResponseEntity.ok(materialService.listarTodos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MaterialResponse> atualizar(@PathVariable Long id, @Valid @RequestBody AtualizarMaterialRequest request) {
        return ResponseEntity.ok(materialService.atualizar(id, request));
    }

    @PostMapping("/{id}/entrada")
    public ResponseEntity<MaterialResponse> entrada(@PathVariable Long id, @Valid @RequestBody EntradaMaterialRequest request) {
        return ResponseEntity.ok(materialService.entrada(id, request));
    }

    @PostMapping("/{id}/saida")
    public ResponseEntity<MaterialResponse> saida(@PathVariable Long id, @Valid @RequestBody SaidaMaterialRequest request) {
        return ResponseEntity.ok(materialService.saida(id, request));
    }
}
