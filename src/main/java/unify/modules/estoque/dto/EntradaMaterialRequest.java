package unify.modules.estoque.dto;

import jakarta.validation.constraints.NotNull;

public record EntradaMaterialRequest(@NotNull Integer quantidade) {
}
