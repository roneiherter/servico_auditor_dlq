package com.example.atv5dlq.application.ports.out.persistence;

import com.example.atv5dlq.core.domain.bo.PedidoErroBO;

public interface PedidoErroRepositoryPort {
    PedidoErroBO salvar(PedidoErroBO pedidoBO);
}