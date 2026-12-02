package unify.modules.dashboard.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import unify.modules.dashboard.dto.DashboardResponse;
import unify.modules.relatorio.dto.RelatorioFinanceiroResponse;
import unify.modules.relatorio.dto.RelatorioPedidosResponse;
import unify.modules.relatorio.service.RelatorioService;

@Service
public class DashboardService {
    private final RelatorioService relatorioService;

    public DashboardService(RelatorioService relatorioService) {
        this.relatorioService = relatorioService;
    }

    @Transactional(readOnly = true)
    public DashboardResponse obterIndicadores() {
        RelatorioPedidosResponse pedidos = relatorioService.obterPedidos();
        RelatorioFinanceiroResponse financeiro = relatorioService.obterFinanceiro();
        return new DashboardResponse(
                relatorioService.contarClientes(),
                pedidos.totalPedidos(),
                pedidos.emProducao(),
                pedidos.entregues(),
                financeiro.totalRecebido(),
                financeiro.totalPendente()
        );
    }
}
