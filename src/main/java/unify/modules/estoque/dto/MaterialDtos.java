package unify.modules.estoque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public final class MaterialDtos {
    private MaterialDtos() {
    }

    public record AtualizarMaterialRequest(
            @NotBlank @Size(max = 255) String nome,
            @NotNull Integer quantidadeMinima) {
    }

    public record CriarMaterialRequest(
            @NotBlank @Size(max = 255) String nome,
            @NotNull Integer quantidadeAtual,
            @NotNull Integer quantidadeMinima) {
    }

    public record EntradaMaterialRequest(@NotNull Integer quantidade) {
    }

    public record MaterialResponse(Long id, String nome, Integer quantidadeAtual,
                                   Integer quantidadeMinima, boolean estoqueBaixo) {
    }

    public record SaidaMaterialRequest(@NotNull Integer quantidade, Long pedidoId) {
    }
}
