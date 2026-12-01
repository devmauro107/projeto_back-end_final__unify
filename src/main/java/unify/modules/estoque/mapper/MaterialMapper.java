package unify.modules.estoque.mapper;

import unify.modules.estoque.dto.CriarMaterialRequest;
import unify.modules.estoque.dto.MaterialResponse;
import unify.modules.estoque.model.Material;

public final class MaterialMapper {
    private MaterialMapper() {
    }

    public static Material paraEntidade(CriarMaterialRequest request) {
        return new Material(request.nome(), request.quantidadeAtual(), request.quantidadeMinima());
    }

    public static MaterialResponse paraResposta(Material material) {
        return new MaterialResponse(material.getId(), material.getNome(),
                material.getQuantidadeAtual(), material.getQuantidadeMinima(), material.isEstoqueBaixo());
    }
}
