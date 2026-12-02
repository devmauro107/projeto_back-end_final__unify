
package unify.modules.notificacao.dto;

import unify.modules.notificacao.model.Notificacao;

import java.time.LocalDateTime;


public record NotificacaoResponseDTO(

        Long id,
        Long pedidoId,
        String mensagem,
        LocalDateTime dataEnvio

) {


    public static NotificacaoResponseDTO fromEntity(Notificacao notificacao) {

        return new NotificacaoResponseDTO(
                notificacao.getId(),
                notificacao.getPedido().getId(),
                notificacao.getMensagem(),
                notificacao.getDataEnvio()
        );
    }
}
