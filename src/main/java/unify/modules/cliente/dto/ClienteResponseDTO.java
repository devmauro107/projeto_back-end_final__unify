
package unify.modules.cliente.dto;

import unify.modules.cliente.model.Cliente;


public record ClienteResponseDTO(
        Long id,
        String nome,
        String telefone,
        String email,
        String endereco
) {


    public static ClienteResponseDTO fromEntity(Cliente cliente) {
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getTelefone(),
                cliente.getEmail(),
                cliente.getEndereco()
        );
    }
}
