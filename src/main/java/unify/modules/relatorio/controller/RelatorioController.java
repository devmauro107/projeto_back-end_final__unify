package unify.modules.relatorio.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import unify.modules.relatorio.dto.RelatorioEstoqueResponse;
import unify.modules.relatorio.dto.RelatorioFinanceiroResponse;
import unify.modules.relatorio.dto.RelatorioPedidosResponse;
import unify.modules.relatorio.service.RelatorioService;

@RestController
@RequestMapping("/relatorios")
@Tag(name = "Relatórios", description = "Relatórios gerenciais de pedidos, financeiro e estoque")
public class RelatorioController {
    private final RelatorioService service;

    public RelatorioController(RelatorioService service) {
        this.service = service;
    }

    @GetMapping("/pedidos")
    @Operation(summary = "Relatório de pedidos", description = "Total de pedidos e quantidades em cada status")
    public RelatorioPedidosResponse pedidos() {
        return service.obterPedidos();
    }

    @GetMapping("/financeiro")
    @Operation(summary = "Relatório financeiro", description = "Valor dos pedidos, total recebido e saldo pendente")
    public RelatorioFinanceiroResponse financeiro() {
        return service.obterFinanceiro();
    }

    @GetMapping("/estoque")
    @Operation(summary = "Relatório de estoque", description = "Materiais disponíveis e alerta de estoque baixo")
    public RelatorioEstoqueResponse estoque() {
        return service.obterEstoque();
    }
}
