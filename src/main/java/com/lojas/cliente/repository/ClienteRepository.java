package com.lojas.cliente.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.lojas.cliente.model.Cliente;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByCpf(String cpf);

    boolean existsByEmail(String email);

    boolean existsByCpfAndIdNot(String cpf, Long id);

    boolean existsByEmailAndIdNot(String email, Long id);

}
// Esse comando cria uma camada com Banco de Dados (BD - repositório) para entidade cliente
// usando o Spring Data JPA, permitido fazer o CRUD -
// Salvar/inserir (Create), Buscar/ler (Read), Atualizar/editar (Update) e Deletar/excluir (delete)