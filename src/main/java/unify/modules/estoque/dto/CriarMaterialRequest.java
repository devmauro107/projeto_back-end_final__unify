package unify.modules.estoque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CriarMaterialRequest(
        @NotBlank @Size(max = 255) String nome,
        @NotNull Integer quantidadeAtual,
        @NotNull Integer quantidadeMinima) {
}
