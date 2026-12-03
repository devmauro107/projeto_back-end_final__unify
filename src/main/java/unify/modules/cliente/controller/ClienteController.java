
package unify.modules.cliente.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import unify.modules.cliente.dto.ClienteRequestDTO;
import unify.modules.cliente.dto.ClienteResponseDTO;
import unify.modules.cliente.service.ClienteService;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;


    @PostMapping
    public ResponseEntity<ClienteResponseDTO> cadastrar(
            @Valid @RequestBody ClienteRequestDTO dados) {

        ClienteResponseDTO cliente = clienteService.cadastrar(dados);

        return ResponseEntity
                .created(URI.create("/clientes/" + cliente.id()))
                .body(cliente);
    }


    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listarTodos() {

        return ResponseEntity.ok(clienteService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(clienteService.buscarPorId(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody ClienteRequestDTO dados) {

        return ResponseEntity.ok(clienteService.atualizar(id, dados));
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {

        clienteService.excluir(id);
    }
}
