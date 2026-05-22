package com.example.atv5dlq.infrastructure.adapters.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoErroJpaRepository extends JpaRepository<PedidoErroEntity, Long> {
}
