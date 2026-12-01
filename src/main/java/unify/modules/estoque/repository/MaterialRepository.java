package unify.modules.estoque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import unify.modules.estoque.model.Material;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {
}
