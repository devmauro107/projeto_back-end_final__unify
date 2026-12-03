package unify.modules.relatorio.service;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import unify.modules.estoque.model.Material;
import unify.modules.pedido.model.StatusPedido;
import unify.modules.relatorio.dto.MaterialEstoqueResponse;
import unify.modules.relatorio.dto.RelatorioEstoqueResponse;
import unify.modules.relatorio.dto.RelatorioFinanceiroResponse;
import unify.modules.relatorio.dto.RelatorioPedidosResponse;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class RelatorioService {
    private final EntityManager entityManager;

    public RelatorioService(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public long contarClientes() {
        return entityManager.createQuery("select count(c) from Cliente c", Long.class).getSingleResult();
    }

    public RelatorioPedidosResponse obterPedidos() {
        List<Object[]> grupos = entityManager.createQuery(
                "select p.status, count(p) from Pedido p group by p.status", Object[].class)
                .getResultList();
        long recebidos = 0, emProducao = 0, finalizados = 0, entregues = 0;
        for (Object[] grupo : grupos) {
            StatusPedido status = (StatusPedido) grupo[0];
            long quantidade = (Long) grupo[1];
            if (status == StatusPedido.RECEBIDO) recebidos = quantidade;
            else if (status == StatusPedido.EM_PRODUCAO) emProducao = quantidade;
            else if (status == StatusPedido.FINALIZADO) finalizados = quantidade;
            else if (status == StatusPedido.ENTREGUE) entregues = quantidade;
        }
        return new RelatorioPedidosResponse(
                recebidos + emProducao + finalizados + entregues,
                recebidos, emProducao, finalizados, entregues);
    }

    public RelatorioFinanceiroResponse obterFinanceiro() {
        BigDecimal faturamento = entityManager.createQuery(
                "select sum(p.valorTotal) from Pedido p", BigDecimal.class).getSingleResult();
        BigDecimal recebido = entityManager.createQuery(
                "select sum(pg.valorPago) from Pagamento pg", BigDecimal.class).getSingleResult();
        // Apura pendências por pedido, respeitando pagamentos parciais e evitando saldo negativo.
        // Group by pedido.id impede duplicação do valor do pedido quando existem parcelas.
        List<Object[]> saldos = entityManager.createQuery("""
                select p.valorTotal, sum(pg.valorPago)
                from Pedido p left join Pagamento pg on pg.pedido = p
                group by p.id, p.valorTotal
                """, Object[].class).getResultList();
        BigDecimal pendente = BigDecimal.ZERO;
        for (Object[] saldo : saldos) {
            BigDecimal valorTotal = (BigDecimal) saldo[0];
            BigDecimal pago = saldo[1] == null ? BigDecimal.ZERO : (BigDecimal) saldo[1];
            BigDecimal restante = valorTotal.subtract(pago);
            if (restante.signum() > 0) pendente = pendente.add(restante);
        }
        return new RelatorioFinanceiroResponse(
                faturamento == null ? BigDecimal.ZERO : faturamento,
                recebido == null ? BigDecimal.ZERO : recebido,
                pendente);
    }

    public RelatorioEstoqueResponse obterEstoque() {
        List<MaterialEstoqueResponse> materiais = entityManager.createQuery(
                "select m from Material m order by m.nome, m.id", Material.class)
                .getResultStream()
                .map(m -> new MaterialEstoqueResponse(
                        m.getId(), m.getNome(), m.getQuantidadeAtual(), m.getQuantidadeMinima(),
                        m.getQuantidadeAtual() <= m.getQuantidadeMinima()))
                .toList();
        long baixos = materiais.stream().filter(MaterialEstoqueResponse::estoqueBaixo).count();
        long quantidade = materiais.stream().mapToLong(MaterialEstoqueResponse::quantidadeAtual).sum();
        return new RelatorioEstoqueResponse(materiais.size(), baixos, quantidade, materiais);
    }
}
