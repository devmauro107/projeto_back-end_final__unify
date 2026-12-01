package unify.modules.estoque.dto;

public record MaterialResponse(Long id, String nome, Integer quantidadeAtual,
                               Integer quantidadeMinima, boolean estoqueBaixo) {
}
