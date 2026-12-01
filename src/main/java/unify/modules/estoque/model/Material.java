package unify.modules.estoque.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import unify.exception.RegraNegocioException;

@Entity
@Table(name = "tb_materiais")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Material {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private Integer quantidadeAtual;
    @Column(nullable = false)
    private Integer quantidadeMinima;

    public Material(String nome, Integer quantidadeAtual, Integer quantidadeMinima) {
        if (quantidadeAtual < 0) {
            throw new RegraNegocioException("A quantidade atual não pode ser negativa.");
        }
        atualizar(nome, quantidadeMinima);
        this.quantidadeAtual = quantidadeAtual;
    }

    public void atualizar(String nome, Integer quantidadeMinima) {
        if (quantidadeMinima < 0) {
            throw new RegraNegocioException("A quantidade mínima não pode ser negativa.");
        }
        this.nome = nome;
        this.quantidadeMinima = quantidadeMinima;
    }

    public void reporEstoque(int quantidade) {
        if (quantidade <= 0 || quantidade > Integer.MAX_VALUE - quantidadeAtual) {
            throw new RegraNegocioException("Quantidade de entrada inválida.");
        }
        quantidadeAtual += quantidade;
    }

    public void debitarEstoque(int quantidade) {
        if (quantidade <= 0) {
            throw new RegraNegocioException("A quantidade deve ser maior que zero.");
        }
        if (quantidade > quantidadeAtual) {
            throw new RegraNegocioException("Estoque insuficiente.");
        }
        quantidadeAtual -= quantidade;
    }

    public boolean isEstoqueBaixo() {
        return quantidadeAtual <= quantidadeMinima;
    }
}
