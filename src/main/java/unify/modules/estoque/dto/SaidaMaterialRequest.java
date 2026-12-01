package unify.modules.estoque.dto;

import jakarta.validation.constraints.NotNull;

public record SaidaMaterialRequest(@NotNull Integer quantidade, Long pedidoId) {
}
