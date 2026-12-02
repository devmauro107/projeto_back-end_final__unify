package unify.modules.relatorio.dto;

public record RelatorioPedidosResponse(
        long totalPedidos,
        long recebidos,
        long emProducao,
        long finalizados,
        long entregues
) {}
