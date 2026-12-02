package unify.modules.relatorio.dto;

import java.math.BigDecimal;

public record RelatorioFinanceiroResponse(
        BigDecimal faturamentoTotal,
        BigDecimal totalRecebido,
        BigDecimal totalPendente
) {}
