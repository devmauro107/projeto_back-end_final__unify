
package unify.modules.notificacao.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import unify.exception.ResourceNotFoundException;
import unify.modules.notificacao.dto.NotificacaoRequestDTO;
import unify.modules.notificacao.dto.NotificacaoResponseDTO;
import unify.modules.notificacao.model.Notificacao;
import unify.modules.notificacao.repository.NotificacaoRepository;
import unify.modules.pedido.model.Pedido;

import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class NotificacaoService {

    private final NotificacaoRepository notificacaoRepository;


    @PersistenceContext
    private EntityManager entityManager;


    @Transactional
    public NotificacaoResponseDTO registrar(NotificacaoRequestDTO dados) {


        Pedido pedido = entityManager.find(Pedido.class, dados.pedidoId());

        if (pedido == null) {
            throw new ResourceNotFoundException(
                    "Pedido não encontrado com o ID: " + dados.pedidoId()
            );
        }

        Notificacao notificacao = new Notificacao();

        notificacao.setPedido(pedido);
        notificacao.setMensagem(dados.mensagem());
        notificacao.setDataEnvio(LocalDateTime.now());


        Notificacao notificacaoSalva =
                notificacaoRepository.save(notificacao);

        return NotificacaoResponseDTO.fromEntity(notificacaoSalva);
    }


    @Transactional(readOnly = true)
    public List<NotificacaoResponseDTO> listarPorPedido(Long pedidoId) {


        Pedido pedido = entityManager.find(Pedido.class, pedidoId);

        if (pedido == null) {
            throw new ResourceNotFoundException(
                    "Pedido não encontrado com o ID: " + pedidoId
            );
        }

        return notificacaoRepository
                .findByPedido_IdOrderByDataEnvioDesc(pedidoId)
                .stream()
                .map(NotificacaoResponseDTO::fromEntity)
                .toList();
    }
}
