package unify.modules.estoque.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import unify.exception.ResourceNotFoundException;
import unify.modules.estoque.dto.MaterialDtos.*;
import unify.modules.estoque.mapper.MaterialMapper;
import unify.modules.estoque.model.Material;
import unify.modules.estoque.model.PedidoMaterial;
import unify.modules.estoque.repository.MaterialRepository;
import unify.modules.estoque.repository.PedidoMaterialRepository;
import unify.modules.pedido.model.Pedido;
import unify.modules.pedido.repository.PedidoRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaterialService {
    private final MaterialRepository materialRepository;
    private final PedidoMaterialRepository pedidoMaterialRepository;
    private final PedidoRepository pedidoRepository;

    @Transactional
    public MaterialResponse criar(CriarMaterialRequest request) {
        Material material = MaterialMapper.paraEntidade(request);
        return MaterialMapper.paraResposta(materialRepository.save(material));
    }

    @Transactional(readOnly = true)
    public List<MaterialResponse> listarTodos() {
        List<MaterialResponse> materiais = new ArrayList<>();
        for (Material material : materialRepository.findAll()) {
            materiais.add(MaterialMapper.paraResposta(material));
        }
        return materiais;
    }

    @Transactional
    public MaterialResponse atualizar(Long id, AtualizarMaterialRequest request) {
        Material material = buscarMaterial(id);
        material.atualizar(request.nome(), request.quantidadeMinima());
        return MaterialMapper.paraResposta(material);
    }

    @Transactional
    public MaterialResponse entrada(Long id, EntradaMaterialRequest request) {
        Material material = buscarMaterial(id);
        material.reporEstoque(request.quantidade());
        return MaterialMapper.paraResposta(material);
    }

    @Transactional
    public MaterialResponse saida(Long id, SaidaMaterialRequest request) {
        Material material = buscarMaterial(id);
        material.debitarEstoque(request.quantidade());
        if (request.pedidoId() != null) {
            Pedido pedido = pedidoRepository.findById(request.pedidoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado."));
            pedidoMaterialRepository.save(new PedidoMaterial(pedido, material, request.quantidade()));
        }
        return MaterialMapper.paraResposta(material);
    }

    private Material buscarMaterial(Long id) {
        return materialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Material não encontrado."));
    }
}
