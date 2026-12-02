package unify.modules.dashboard.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import unify.modules.dashboard.dto.DashboardResponse;
import unify.modules.dashboard.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
@Tag(name = "Dashboard", description = "Indicadores gerais do negócio")
public class DashboardController {
    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    @Operation(summary = "Consultar indicadores", description = "Totais de clientes, pedidos, produção, entregas, recebimentos e saldo pendente")
    public DashboardResponse obterIndicadores() {
        return dashboardService.obterIndicadores();
    }
}
