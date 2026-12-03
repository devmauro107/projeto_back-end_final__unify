
package unify.modules.notificacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import unify.modules.notificacao.model.Notificacao;

import java.util.List;


@Repository
public interface NotificacaoRepository extends JpaRepository<Notificacao, Long> {

    List<Notificacao> findByPedido_IdOrderByDataEnvioDesc(Long pedidoId);

}
