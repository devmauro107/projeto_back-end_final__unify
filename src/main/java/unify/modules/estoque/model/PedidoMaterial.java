package unify.modules.estoque.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import unify.modules.pedido.model.Pedido;

@Entity
@Table(name = "tb_pedido_materiais")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PedidoMaterial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "material_id", nullable = false)
    private Material material;
    @Column(nullable = false)
    private Integer quantidadeUtilizada;

    public PedidoMaterial(Pedido pedido, Material material, Integer quantidadeUtilizada) {
        this.pedido = pedido;
        this.material = material;
        this.quantidadeUtilizada = quantidadeUtilizada;
    }
}
