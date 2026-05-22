package com.example.atv5dlq.infrastructure.adapters.out.persistence;

import java.util.Date;

import org.springframework.stereotype.Repository;

import com.example.atv5dlq.application.ports.out.persistence.PedidoErroRepositoryPort;
import com.example.atv5dlq.core.domain.bo.PedidoErroBO;

@Repository
public class PedidoErroRepositoryAdapter implements PedidoErroRepositoryPort {

    private final PedidoErroJpaRepository repository;

    public PedidoErroRepositoryAdapter(PedidoErroJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public PedidoErroBO salvar(PedidoErroBO pedidoBO) {
        PedidoErroEntity entity = mapToEntity(pedidoBO);
        if (entity.getTimestamp() == null) {
            entity.setTimestamp(new Date());
        }
        PedidoErroEntity saved = repository.save(entity);
        return mapToBo(saved);
    }

    private PedidoErroEntity mapToEntity(PedidoErroBO bo) {
        PedidoErroEntity entity = new PedidoErroEntity();
        entity.setQueueName(bo.getQueueName());
        entity.setPayload(bo.getPayload());
        entity.setTimestamp(bo.getTimestamp());
        entity.setStatus(bo.getStatus());
        entity.setSeverity(bo.getSeverity());
        return entity;
    }

    private PedidoErroBO mapToBo(PedidoErroEntity entity) {
        PedidoErroBO bo = new PedidoErroBO();
        bo.setQueueName(entity.getQueueName());
        bo.setPayload(entity.getPayload());
        bo.setTimestamp(entity.getTimestamp());
        bo.setStatus(entity.getStatus());
        bo.setSeverity(entity.getSeverity());
        return bo;
    }
}
