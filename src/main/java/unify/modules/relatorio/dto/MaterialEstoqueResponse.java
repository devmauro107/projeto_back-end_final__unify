package unify.modules.relatorio.dto;

public record MaterialEstoqueResponse(
        Long id,
        String nome,
        Integer quantidadeAtual,
        Integer quantidadeMinima,
        boolean estoqueBaixo
) {}
