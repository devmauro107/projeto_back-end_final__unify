package unify.modules.estoque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import unify.modules.estoque.model.PedidoMaterial;

@Repository
public interface PedidoMaterialRepository extends JpaRepository<PedidoMaterial, Long> {
}
