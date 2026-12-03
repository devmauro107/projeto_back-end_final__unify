package unify.modules.relatorio.dto;

import java.util.List;

public record RelatorioEstoqueResponse(
        long totalMateriais,
        long materiaisComEstoqueBaixo,
        long quantidadeTotalDisponivel,
        List<MaterialEstoqueResponse> materiais
) {}
