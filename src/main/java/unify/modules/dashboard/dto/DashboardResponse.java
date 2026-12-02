package unify.modules.dashboard.dto;

import java.math.BigDecimal;

public record DashboardResponse(
        long totalClientes,
        long totalPedidos,
        long pedidosEmProducao,
        long pedidosEntregues,
        BigDecimal totalRecebido,
        BigDecimal totalPendente
) {}
