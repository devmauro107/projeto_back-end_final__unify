package unify.modules.estoque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AtualizarMaterialRequest(
        @NotBlank @Size(max = 255) String nome,
        @NotNull Integer quantidadeMinima) {
}
